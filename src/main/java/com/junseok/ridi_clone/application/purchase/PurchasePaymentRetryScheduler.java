package com.junseok.ridi_clone.application.purchase;

import com.junseok.ridi_clone.application.purchase.strategy.PurchaseOwnershipStrategy;
import com.junseok.ridi_clone.domain.purchase.PaymentRecord;
import com.junseok.ridi_clone.domain.purchase.PaymentStatus;
import com.junseok.ridi_clone.infrastructure.persistence.purchase.PaymentRecordRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PurchasePaymentRetryScheduler {

  private static final int MAX_RETRY_COUNT = 5;

  private final PaymentRecordRepository paymentRecordRepository;
  private final List<PurchaseOwnershipStrategy> purchaseOwnershipStrategies;
  private final PurchaseTxService purchaseTxService;

  @Scheduled(
    fixedDelayString = "${purchase.retry.fixed-delay-ms:30000}"
  )
  public void retryOwnershipCreation() {
    List<PaymentRecord> payments = paymentRecordRepository
      .findTop20ByStatusAndRetryCountLessThan(
        PaymentStatus.PAID,
        MAX_RETRY_COUNT
      );

    for (PaymentRecord payment : payments) {
      PurchaseOwnershipStrategy strategy = purchaseOwnershipStrategies
        .stream()
        .filter(s -> s.supports(payment.getPurchaseTargetType()))
        .findFirst()
        .orElse(null);

      if (strategy == null) {
        continue;
      }

      try {
        purchaseTxService.tryCreateOwnership(
          payment.getId(),
          payment.getUserId(),
          strategy,
          payment.getPurchaseType(),
          payment.getPurchaseTargetType(),
          payment.getTargetId(),
          payment.getRentalPeriod()
        );
      } catch (Exception e) {
        purchaseTxService.markOwnershipFailed(
          payment.getId(),
          strategy,
          e.getMessage()
        );
      }
    }
  }
}

