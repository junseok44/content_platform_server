package com.junseok.ridi_clone.domain.content;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.purchase.PricePolicy;
import com.junseok.ridi_clone.domain.purchase.Purchaseable;
import jakarta.persistence.Embedded;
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
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
  name = "volume",
  uniqueConstraints = @UniqueConstraint(
    columnNames = { "content_id", "order_number" }
  )
)
public class Volume extends BaseEntity implements Purchaseable {

  private String thumbnailUrl;

  @Setter
  private String title;

  private LocalDateTime publishedAt;

  private Integer pageCount;

  private Integer fileSizeMB;

  private String storagePath;

  @Enumerated(EnumType.STRING)
  private DataProvider dataProvider;

  private Integer orderNumber;

  @Embedded
  private PricePolicy pricePolicy;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "content_id", nullable = false)
  private Content content;

  public Volume(
    String thumbnailUrl,
    String title,
    LocalDateTime publishedAt,
    Integer pageCount,
    Integer fileSizeMB,
    Integer orderNumber,
    PricePolicy pricePolicy,
    Content content
  ) {
    this.thumbnailUrl = thumbnailUrl;
    this.content = content;
    this.title = this.content.getTitle() + " " + orderNumber;
    this.publishedAt = publishedAt;
    this.pageCount = pageCount;
    this.fileSizeMB = fileSizeMB;
    this.orderNumber = orderNumber;
    this.pricePolicy = pricePolicy;
  }

  @Override
  public PricePolicy getPricePolicy() {
    return pricePolicy;
  }
}
