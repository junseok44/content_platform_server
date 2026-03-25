package com.junseok.ridi_clone.application.purchase.strategy;

import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;

public interface PurchaseOwnershipStrategy {
  boolean supports(PurchaseTargetType purchaseTargetType);

  void registerOwnership(
    Long userId,
    Long targetId,
    PurchaseType purchaseType,
    int rentalPeriod
  );
}
