package com.junseok.ridi_clone.application.purchase;

import com.junseok.ridi_clone.application.purchase.resolver.PurchaseTargetResolver;
import com.junseok.ridi_clone.application.purchase.strategy.PurchaseOwnershipStrategy;
import com.junseok.ridi_clone.domain.purchase.PricePolicy;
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
    pricePolicy.validatePurchaseType(purchaseRequestDto.getPurchaseType());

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

    // 구매 처리
    paymentClient.purchase(userId, price);
    // 구매 완료 후, 소유권 등록.
    purchaseTxService.registerOwnership(
      userId,
      purchaseRequestDto,
      purchaseOwnershipStrategy,
      pricePolicy.getRentalPeriod()
    );
  }
}
