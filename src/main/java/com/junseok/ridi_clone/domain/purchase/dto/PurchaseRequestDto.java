package com.junseok.ridi_clone.domain.purchase.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PurchaseRequestDto {

  @NotNull(message = "구매 타입은 필수입니다.")
  private PurchaseType purchaseType;

  @NotNull(message = "구매 상품 타입은 필수입니다.")
  private PurchaseTargetType purchaseContentType;

  @NotNull(message = "구매 상품 ID는 필수입니다.")
  private Long targetId;
}
