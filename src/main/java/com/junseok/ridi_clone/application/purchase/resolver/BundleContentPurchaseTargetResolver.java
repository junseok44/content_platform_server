package com.junseok.ridi_clone.application.purchase.resolver;

import com.junseok.ridi_clone.domain.purchase.Purchaseable;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.infrastructure.persistence.content.BundleContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BundleContentPurchaseTargetResolver
  implements PurchaseTargetResolver {

  private final BundleContentRepository bundleContentRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.BUNDLE_CONTENT;
  }

  @Override
  public Purchaseable resolve(PurchaseRequestDto purchaseRequestDto) {
    return bundleContentRepository
      .findById(purchaseRequestDto.getTargetId())
      .orElseThrow(() -> new RuntimeException("BundleContent not found"));
  }
}
