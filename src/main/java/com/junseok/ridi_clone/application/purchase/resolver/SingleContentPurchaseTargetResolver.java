package com.junseok.ridi_clone.application.purchase.resolver;

import com.junseok.ridi_clone.domain.purchase.Purchaseable;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.infrastructure.persistence.content.SingleContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class SingleContentPurchaseTargetResolver
  implements PurchaseTargetResolver {

  private final SingleContentRepository singleContentRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.SINGLE_CONTENT;
  }

  @Override
  public Purchaseable resolve(PurchaseRequestDto purchaseRequestDto) {
    return singleContentRepository
      .findById(purchaseRequestDto.getTargetId())
      .orElseThrow(() -> new RuntimeException("SingleContent not found"));
  }
}
