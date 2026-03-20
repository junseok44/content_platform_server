package com.junseok.ridi_clone.domain.purchase;

import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PricePolicy {

  private boolean isRentalAvailable;

  private int rentalPrice;

  private int rentalPeriod;

  private boolean isPurchaseAvailable;

  private int purchasePrice;
}
