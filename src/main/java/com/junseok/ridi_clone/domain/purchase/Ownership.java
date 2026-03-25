package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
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

  public Ownership(User user, Volume volume) {
    this.user = user;
    this.volume = volume;
    this.type = OwnershipType.PURCHASE;
    this.expireDate = null;
  }

  public Ownership(
    User user,
    Volume volume,
    OwnershipType ownershipType,
    LocalDateTime expireDate
  ) {
    this.user = user;
    this.volume = volume;
    this.type = ownershipType;
    this.expireDate = ownershipType == OwnershipType.RENTAL ? expireDate : null;
  }

  public static Ownership from(
    User user,
    Volume volume,
    PurchaseType type,
    int rentalPeriod
  ) {
    return switch (type) {
      case PURCHASE -> purchase(user, volume);
      case RENTAL -> rental(user, volume, rentalPeriod);
    };
  }

  public static Ownership purchase(User user, Volume volume) {
    return new Ownership(user, volume);
  }

  public static Ownership rental(User user, Volume volume, int rentalPeriod) {
    LocalDateTime expireDate = LocalDateTime.now().plusDays(rentalPeriod);

    if (expireDate == null) {
      throw new IllegalStateException("대여 기간이 없습니다.");
    }

    if (expireDate.isBefore(LocalDateTime.now())) {
      throw new IllegalStateException("대여 기간이 이전입니다.");
    }

    return new Ownership(user, volume, OwnershipType.RENTAL, expireDate);
  }
}
