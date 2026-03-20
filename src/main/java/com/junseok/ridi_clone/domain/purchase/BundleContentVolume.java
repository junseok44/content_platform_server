package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.content.Volume;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
  name = "bundle_content_volume",
  uniqueConstraints = @UniqueConstraint(
    columnNames = { "bundle_content_id", "volume_id" }
  )
)
public class BundleContentVolume extends BaseEntity {

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "bundle_content_id", nullable = false)
  private BundleContent bundleContent;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "volume_id", nullable = false)
  private Volume volume;
}
