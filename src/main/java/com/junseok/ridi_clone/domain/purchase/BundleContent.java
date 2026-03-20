package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.content.Author;
import com.junseok.ridi_clone.domain.content.Content;
import com.junseok.ridi_clone.domain.content.Publisher;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BundleContent extends Content implements Purchaseable {

  @Embedded
  private PricePolicy pricePolicy;

  @OneToMany(
    mappedBy = "bundleContent",
    cascade = CascadeType.ALL,
    orphanRemoval = true
  )
  private List<BundleContentVolume> bundleContentVolumes;

  public BundleContent(
    String title,
    String description,
    Publisher publisher,
    Author author,
    String thumbnailUrl,
    PricePolicy pricePolicy
  ) {
    super(title, description, publisher, author, thumbnailUrl);
    this.pricePolicy = pricePolicy;
  }

  public static BundleContent of(Content content, PricePolicy pricePolicy) {
    return new BundleContent(
      content.getTitle(),
      content.getDescription(),
      content.getPublisher(),
      content.getAuthor(),
      content.getThumbnailUrl(),
      pricePolicy
    );
  }

  @Override
  public PricePolicy getPricePolicy() {
    return pricePolicy;
  }
}
