package com.junseok.ridi_clone.interfaces.common;

import com.junseok.ridi_clone.domain.purchase.exception.OwnershipPendingException;
import com.junseok.ridi_clone.domain.purchase.exception.PaymentFailedException;
import com.junseok.ridi_clone.domain.purchase.exception.PurchaseException;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(OwnershipPendingException.class)
  public ResponseEntity<ErrorResponse> handleOwnershipPending(
    OwnershipPendingException e
  ) {
    return ResponseEntity
      .status(HttpStatus.ACCEPTED)
      .body(
        new ErrorResponse(
          "OWNERSHIP_PENDING",
          e.getMessage(),
          e.getPaymentRecordId()
        )
      );
  }

  @ExceptionHandler(PaymentFailedException.class)
  public ResponseEntity<ErrorResponse> handlePaymentFailed(
    PaymentFailedException e
  ) {
    return ResponseEntity
      .status(HttpStatus.BAD_GATEWAY)
      .body(new ErrorResponse("PAYMENT_FAILED", e.getMessage(), null));
  }

  @ExceptionHandler(PurchaseException.class)
  public ResponseEntity<ErrorResponse> handlePurchaseException(
    PurchaseException e
  ) {
    return ResponseEntity
      .status(HttpStatus.BAD_REQUEST)
      .body(new ErrorResponse("PURCHASE_ERROR", e.getMessage(), null));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(
    MethodArgumentNotValidException e
  ) {
    String message = e
      .getBindingResult()
      .getFieldErrors()
      .stream()
      .map(err -> err.getField() + ": " + err.getDefaultMessage())
      .collect(Collectors.joining(", "));

    return ResponseEntity
      .status(HttpStatus.BAD_REQUEST)
      .body(new ErrorResponse("VALIDATION_ERROR", message, null));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleUnexpected(Exception e) {
    log.error("Unexpected error", e);
    return ResponseEntity
      .status(HttpStatus.INTERNAL_SERVER_ERROR)
      .body(
        new ErrorResponse("INTERNAL_ERROR", e.getMessage(), null)
      );
  }
}

