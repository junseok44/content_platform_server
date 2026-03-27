package com.junseok.ridi_clone.application.purchase.resolver;

import com.junseok.ridi_clone.domain.purchase.Purchaseable;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;

public interface PurchaseTargetResolver {
  boolean supports(PurchaseTargetType purchaseTargetType);

  Purchaseable resolve(PurchaseRequestDto purchaseRequestDto);
}
