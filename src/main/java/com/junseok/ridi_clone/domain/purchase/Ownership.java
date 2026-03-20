package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
  name = "ownership",
  uniqueConstraints = @UniqueConstraint(
    columnNames = { "user_id", "volume_id" }
  )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ownership extends BaseEntity {

  @Enumerated(EnumType.STRING)
  private OwnershipType type;

  private LocalDateTime expireDate;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "volume_id", nullable = false)
  private Volume volume;
}
