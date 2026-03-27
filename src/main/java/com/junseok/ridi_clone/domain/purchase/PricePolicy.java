package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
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

  public void validatePurchaseType(PurchaseType type) {
    if (type == PurchaseType.PURCHASE && !isPurchaseAvailable) {
      throw new IllegalStateException("구매 가능한 상품이 아닙니다.");
    }
    if (type == PurchaseType.RENTAL && !isRentalAvailable) {
      throw new IllegalStateException("대여 가능한 상품이 아닙니다.");
    }
  }

  public int getPriceFor(PurchaseType type) {
    if (type == PurchaseType.PURCHASE) {
      return purchasePrice;
    }
    if (type == PurchaseType.RENTAL) {
      return rentalPrice;
    }
    throw new IllegalStateException("구매 가능한 상품이 아닙니다.");
  }
}
