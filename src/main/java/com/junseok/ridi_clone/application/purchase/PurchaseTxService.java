package com.junseok.ridi_clone.application.purchase;

import com.junseok.ridi_clone.application.purchase.strategy.PurchaseOwnershipStrategy;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseTxService {

  @Transactional
  public void registerOwnership(
    Long userId,
    PurchaseRequestDto req,
    PurchaseOwnershipStrategy strategy,
    int rentalPeriod
  ) {
    strategy.registerOwnership(
      userId,
      req.getTargetId(),
      req.getPurchaseType(),
      rentalPeriod
    );
  }
}
