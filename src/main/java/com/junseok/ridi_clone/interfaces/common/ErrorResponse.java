package com.junseok.ridi_clone.interfaces.common;

public record ErrorResponse(
  String code,
  String message,
  Long paymentRecordId
) {}

