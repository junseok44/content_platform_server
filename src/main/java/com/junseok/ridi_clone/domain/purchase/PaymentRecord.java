package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseTargetType;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payment_record")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PaymentRecord extends BaseEntity {

  @Enumerated(EnumType.STRING)
  private PaymentStatus status;

  private Long userId;

  @Enumerated(EnumType.STRING)
  private PurchaseType purchaseType;

  @Enumerated(EnumType.STRING)
  private PurchaseTargetType purchaseTargetType;

  private Long targetId;

  private Integer amount;

  private Integer rentalPeriod;

  private Integer retryCount = 0;

  private String lastErrorMessage;

  private LocalDateTime lastAttemptAt;

  public PaymentRecord(
    Long userId,
    PurchaseType purchaseType,
    PurchaseTargetType purchaseTargetType,
    Long targetId,
    Integer amount,
    Integer rentalPeriod,
    PaymentStatus status
  ) {
    this.userId = userId;
    this.purchaseType = purchaseType;
    this.purchaseTargetType = purchaseTargetType;
    this.targetId = targetId;
    this.amount = amount;
    this.rentalPeriod = rentalPeriod;
    this.status = status;
  }

  public void markPaid() {
    this.status = PaymentStatus.PAID;
  }

  public void markCompleted() {
    this.status = PaymentStatus.COMPLETED;
  }

  public void markPaymentFailed(String message) {
    this.status = PaymentStatus.PAYMENT_FAILED;
    this.lastErrorMessage = message;
    this.lastAttemptAt = LocalDateTime.now();
  }

  public void markOwnershipFailed(String message) {
    this.status = PaymentStatus.PAID; // 결제는 성공한 상태이므로 PAID 유지
    this.lastErrorMessage = message;
    this.lastAttemptAt = LocalDateTime.now();
    this.retryCount = this.retryCount + 1;
  }
}

