package com.junseok.ridi_clone.application.purchase;

import com.junseok.ridi_clone.application.purchase.resolver.PurchaseTargetResolver;
import com.junseok.ridi_clone.application.purchase.strategy.PurchaseOwnershipStrategy;
import com.junseok.ridi_clone.domain.purchase.PricePolicy;
import com.junseok.ridi_clone.domain.purchase.exception.PurchaseNotAllowedException;
import com.junseok.ridi_clone.domain.purchase.exception.OwnershipPendingException;
import com.junseok.ridi_clone.domain.purchase.exception.PaymentFailedException;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.infrastructure.payment.PaymentClient;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PurchaseService {

  private final List<PurchaseTargetResolver> purchaseTargetResolvers;
  private final PaymentClient paymentClient;
  private final List<PurchaseOwnershipStrategy> purchaseOwnershipStrategies;
  private final PurchaseTxService purchaseTxService;

  public void purchase(Long userId, PurchaseRequestDto purchaseRequestDto) {
    // 구매하려는 상품을 바탕으로, 그 구매 상품을 조회하여 Purchaseable 객체를 얻는다.
    PurchaseTargetResolver purchaseTargetResolver = purchaseTargetResolvers
      .stream()
      .filter(resolver ->
        resolver.supports(purchaseRequestDto.getPurchaseContentType())
      )
      .findFirst()
      .orElseThrow(() ->
        new RuntimeException("PurchaseTargetResolver not found")
      );

    // 단일 Volume이나, 아니면 BundleContent이거나, 아니면 SingleContent이거나.
    PricePolicy pricePolicy = purchaseTargetResolver
      .resolve(purchaseRequestDto)
      .getPricePolicy();

    // 그리고 구매 가능한지 조회한다.
    try {
      pricePolicy.validatePurchaseType(purchaseRequestDto.getPurchaseType());
    } catch (IllegalStateException e) {
      throw new PurchaseNotAllowedException(e.getMessage(), e);
    }

    Integer price = pricePolicy.getPriceFor(
      purchaseRequestDto.getPurchaseType()
    );

    PurchaseOwnershipStrategy purchaseOwnershipStrategy = purchaseOwnershipStrategies
      .stream()
      .filter(strategy ->
        strategy.supports(purchaseRequestDto.getPurchaseContentType())
      )
      .findFirst()
      .orElseThrow(() ->
        new RuntimeException("PurchaseOwnershipStrategy not found")
      );

    int rentalPeriod = pricePolicy.getRentalPeriod();

    Long paymentRecordId = purchaseTxService.createPaymentRecord(
      userId,
      purchaseRequestDto,
      price,
      rentalPeriod
    );

    boolean paidMarked = false;
    try {
      // 구매 처리(외부 결제)
      paymentClient.purchase(userId, price);

      // 결제 성공 시 PAID 상태로 전환(커밋된 상태로 남겨 재시도 기반 생성)
      purchaseTxService.markPaid(paymentRecordId);
      paidMarked = true;

      // 결제 완료 후 소유권 생성 시도
      purchaseTxService.tryCreateOwnership(
        paymentRecordId,
        userId,
        purchaseOwnershipStrategy,
        purchaseRequestDto.getPurchaseType(),
        purchaseRequestDto.getPurchaseContentType(),
        purchaseRequestDto.getTargetId(),
        rentalPeriod
      );
    } catch (Exception e) {
      if (paidMarked) {
        // 결제는 성공했지만 DB 처리/소유권 생성이 실패했다.
        purchaseTxService.markOwnershipFailed(
          paymentRecordId,
          purchaseOwnershipStrategy,
          e.getMessage()
        );
        throw new OwnershipPendingException(paymentRecordId, e);
      }

      // 결제 자체가 실패했다.
      purchaseTxService.markPaymentFailed(paymentRecordId, e.getMessage());
      throw new PaymentFailedException("결제 실패", e);
    }
  }
}
