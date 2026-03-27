package com.junseok.ridi_clone.domain.purchase.exception;

public class PurchaseException extends RuntimeException {

  public PurchaseException(String message) {
    super(message);
  }

  public PurchaseException(String message, Throwable cause) {
    super(message, cause);
  }
}

