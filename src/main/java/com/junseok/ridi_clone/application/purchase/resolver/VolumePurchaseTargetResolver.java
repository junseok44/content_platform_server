package com.junseok.ridi_clone.application.purchase.resolver;

import com.junseok.ridi_clone.domain.purchase.Purchaseable;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.infrastructure.persistence.content.VolumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class VolumePurchaseTargetResolver implements PurchaseTargetResolver {

  private final VolumeRepository volumeRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.VOLUME;
  }

  @Override
  public Purchaseable resolve(PurchaseRequestDto purchaseRequestDto) {
    return volumeRepository
      .findById(purchaseRequestDto.getTargetId())
      .orElseThrow(() -> new RuntimeException("Volume not found"));
  }
}
