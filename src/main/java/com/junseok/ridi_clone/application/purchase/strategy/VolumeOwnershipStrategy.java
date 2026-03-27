package com.junseok.ridi_clone.application.purchase.strategy;

import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.purchase.Ownership;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
import com.junseok.ridi_clone.domain.user.User;
import com.junseok.ridi_clone.infrastructure.persistence.content.OwnershipRepository;
import com.junseok.ridi_clone.infrastructure.persistence.content.VolumeRepository;
import com.junseok.ridi_clone.infrastructure.persistence.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VolumeOwnershipStrategy implements PurchaseOwnershipStrategy {

  private final VolumeRepository volumeRepository;
  private final OwnershipRepository ownershipRepository;
  private final UserRepository userRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.VOLUME;
  }

  @Override
  public void registerOwnership(
    Long userId,
    Long targetId,
    PurchaseType purchaseType,
    int rentalPeriod
  ) {
    // 단일 volume에 대한 소유권 등록.
    Volume volume = volumeRepository
      .findById(targetId)
      .orElseThrow(() -> new RuntimeException("Volume not found"));

    User user = userRepository
      .findById(userId)
      .orElseThrow(() -> new RuntimeException("User not found"));

    if (ownershipRepository.findByUserAndVolume(user, volume).isPresent()) {
      // 이미 소유권이 존재하면 재시도에 대비해 중복 생성하지 않는다.
      return;
    }

    Ownership ownership = Ownership.from(
      user,
      volume,
      purchaseType,
      rentalPeriod
    );

    ownershipRepository.save(ownership);
  }
}
