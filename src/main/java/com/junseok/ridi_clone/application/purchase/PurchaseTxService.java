package com.junseok.ridi_clone.application.purchase;

import com.junseok.ridi_clone.application.purchase.strategy.PurchaseOwnershipStrategy;
import com.junseok.ridi_clone.domain.purchase.PaymentRecord;
import com.junseok.ridi_clone.domain.purchase.PaymentStatus;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
import com.junseok.ridi_clone.infrastructure.persistence.purchase.PaymentRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PurchaseTxService {

  private final PaymentRecordRepository paymentRecordRepository;

  @Transactional
  public Long createPaymentRecord(
    Long userId,
    PurchaseRequestDto req,
    int amount,
    int rentalPeriod
  ) {
    PaymentRecord paymentRecord = new PaymentRecord(
      userId,
      req.getPurchaseType(),
      req.getPurchaseContentType(),
      req.getTargetId(),
      amount,
      rentalPeriod,
      PaymentStatus.REQUESTED
    );
    paymentRecordRepository.save(paymentRecord);
    return paymentRecord.getId();
  }

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void markPaid(Long paymentRecordId) {
    PaymentRecord paymentRecord = paymentRecordRepository
      .findById(paymentRecordId)
      .orElseThrow(() -> new RuntimeException("PaymentRecord not found"));
    paymentRecord.markPaid();
    paymentRecordRepository.save(paymentRecord);
  }

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void markPaymentFailed(Long paymentRecordId, String message) {
    PaymentRecord paymentRecord = paymentRecordRepository
      .findById(paymentRecordId)
      .orElseThrow(() -> new RuntimeException("PaymentRecord not found"));
    paymentRecord.markPaymentFailed(message);
    paymentRecordRepository.save(paymentRecord);
  }

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void markOwnershipFailed(
    Long paymentRecordId,
    PurchaseOwnershipStrategy strategy,
    String message
  ) {
    PaymentRecord paymentRecord = paymentRecordRepository
      .findById(paymentRecordId)
      .orElseThrow(() -> new RuntimeException("PaymentRecord not found"));
    paymentRecord.markOwnershipFailed(message);
    paymentRecordRepository.save(paymentRecord);
  }

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void tryCreateOwnership(
    Long paymentRecordId,
    Long userId,
    PurchaseOwnershipStrategy strategy,
    PurchaseType purchaseType,
    PurchaseTargetType purchaseTargetType,
    Long targetId,
    int rentalPeriod
  ) {
    // paymentRecordId로부터 payment 정보를 다시 검증해야 하지만,
    // 지금은 최소 구현이므로 strategy/purchase 정보는 caller에서 넘긴다.
    strategy.registerOwnership(userId, targetId, purchaseType, rentalPeriod);

    PaymentRecord paymentRecord = paymentRecordRepository
      .findById(paymentRecordId)
      .orElseThrow(() -> new RuntimeException("PaymentRecord not found"));
    paymentRecord.markCompleted();
    paymentRecordRepository.save(paymentRecord);
  }
}
