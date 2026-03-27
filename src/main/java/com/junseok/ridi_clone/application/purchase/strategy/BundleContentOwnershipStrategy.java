package com.junseok.ridi_clone.application.purchase.strategy;

import com.junseok.ridi_clone.domain.purchase.Ownership;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
import com.junseok.ridi_clone.domain.user.User;
import com.junseok.ridi_clone.infrastructure.persistence.content.BundleContentRepository;
import com.junseok.ridi_clone.infrastructure.persistence.content.BundleContentVolumeRepository;
import com.junseok.ridi_clone.infrastructure.persistence.content.OwnershipRepository;
import com.junseok.ridi_clone.infrastructure.persistence.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BundleContentOwnershipStrategy
  implements PurchaseOwnershipStrategy {

  private final OwnershipRepository ownershipRepository;
  private final UserRepository userRepository;
  private final BundleContentRepository bundleContentRepository;
  private final BundleContentVolumeRepository bundleContentVolumeRepository;

  @Override
  public boolean supports(PurchaseTargetType purchaseTargetType) {
    return purchaseTargetType == PurchaseTargetType.BUNDLE_CONTENT;
  }

  @Override
  public void registerOwnership(
    Long userId,
    Long targetId,
    PurchaseType purchaseType,
    int rentalPeriod
  ) {
    User user = userRepository
      .findById(userId)
      .orElseThrow(() -> new RuntimeException("User not found"));

    bundleContentRepository
      .findById(targetId)
      .orElseThrow(() -> new RuntimeException("BundleContent not found"));

    bundleContentVolumeRepository
      .findByBundleContentId(targetId)
      .forEach(bundleContentVolume -> {
        if (
          ownershipRepository
            .findByUserAndVolume(user, bundleContentVolume.getVolume())
            .isPresent()
        ) {
          return;
        }

        Ownership ownership = Ownership.from(
          user,
          bundleContentVolume.getVolume(),
          purchaseType,
          rentalPeriod
        );

        ownershipRepository.save(ownership);
      });
  }
}
