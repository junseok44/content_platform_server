package com.junseok.ridi_clone.domain.purchase.exception;

public class PurchaseNotAllowedException extends PurchaseException {

  public PurchaseNotAllowedException(String message) {
    super(message);
  }

  public PurchaseNotAllowedException(String message, Throwable cause) {
    super(message, cause);
  }
}

