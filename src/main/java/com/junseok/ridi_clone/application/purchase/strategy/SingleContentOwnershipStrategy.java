package com.junseok.ridi_clone.application.purchase.strategy;

import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.purchase.Ownership;
import com.junseok.ridi_clone.domain.purchase.SingleContent;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
import com.junseok.ridi_clone.domain.user.User;
import com.junseok.ridi_clone.infrastructure.persistence.content.OwnershipRepository;
import com.junseok.ridi_clone.infrastructure.persistence.content.SingleContentRepository;
import com.junseok.ridi_clone.infrastructure.persistence.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class SingleContentOwnershipStrategy
  implements PurchaseOwnershipStrategy {

  private final SingleContentRepository singleContentRepository;
  private final OwnershipRepository ownershipRepository;
  private final UserRepository userRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.SINGLE_CONTENT;
  }

  @Override
  @Transactional
  public void registerOwnership(
    Long userId,
    Long targetId,
    PurchaseType purchaseType,
    int rentalPeriod
  ) {
    SingleContent singleContent = singleContentRepository
      .findById(targetId)
      .orElseThrow(() -> new RuntimeException("SingleContent not found"));

    User user = userRepository
      .findById(userId)
      .orElseThrow(() -> new RuntimeException("User not found"));

    for (Volume volume : singleContent.getVolumes()) {
      if (ownershipRepository.findByUserAndVolume(user, volume).isPresent()) {
        continue;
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
}
