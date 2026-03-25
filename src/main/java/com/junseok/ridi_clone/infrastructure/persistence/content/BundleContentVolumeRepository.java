package com.junseok.ridi_clone.infrastructure.persistence.content;

import com.junseok.ridi_clone.domain.purchase.BundleContentVolume;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BundleContentVolumeRepository
  extends JpaRepository<BundleContentVolume, Long> {
  @Query(
    "SELECT bcv FROM BundleContentVolume bcv WHERE bcv.bundleContent.id = :bundleContentId"
  )
  List<BundleContentVolume> findByBundleContentId(
    @Param("bundleContentId") Long bundleContentId
  );
}
