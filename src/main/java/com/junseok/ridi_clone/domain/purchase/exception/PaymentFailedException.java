package com.junseok.ridi_clone.domain.purchase.exception;

public class PaymentFailedException extends PurchaseException {

  public PaymentFailedException(String message) {
    super(message);
  }

  public PaymentFailedException(String message, Throwable cause) {
    super(message, cause);
  }
}

