package com.junseok.ridi_clone.infrastructure.persistence.content;

import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.purchase.Ownership;
import com.junseok.ridi_clone.domain.user.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OwnershipRepository extends JpaRepository<Ownership, Long> {
  @Query(
    "SELECT o FROM Ownership o WHERE o.user.id = :userId AND o.volume.id = :volumeId"
  )
  Optional<Ownership> findByUserIdAndVolumeId(Long userId, Long volumeId);

  Optional<Ownership> findByUserAndVolume(User user, Volume volume);
}
