package com.junseok.ridi_clone.domain.purchase.exception;

public class OwnershipPendingException extends PurchaseException {

  private final Long paymentRecordId;

  public OwnershipPendingException(Long paymentRecordId, Throwable cause) {
    super("소유권 생성이 지연/실패하여 재시도됩니다. paymentRecordId=" + paymentRecordId, cause);
    this.paymentRecordId = paymentRecordId;
  }

  public Long getPaymentRecordId() {
    return paymentRecordId;
  }
}

