package com.junseok.ridi_clone.domain.purchase;

import com.junseok.ridi_clone.domain.content.Author;
import com.junseok.ridi_clone.domain.content.Content;
import com.junseok.ridi_clone.domain.content.Publisher;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SingleContent extends Content implements Purchaseable {

  private PricePolicy pricePolicy;

  public SingleContent(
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

  public static SingleContent of(Content content, PricePolicy pricePolicy) {
    return new SingleContent(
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
