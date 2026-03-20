package com.junseok.ridi_clone.domain.content;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Content extends BaseEntity {

  @Column(nullable = false)
  private String title;

  @Column(length = 500)
  private String description;

  @ManyToOne(fetch = FetchType.LAZY)
  private Publisher publisher;

  @ManyToOne(fetch = FetchType.LAZY)
  private Author author;

  private boolean isFinished = false;

  @Column(length = 500)
  private String thumbnailUrl;

  private LocalDateTime lastUpdatedAt;

  @OneToMany(
    mappedBy = "content",
    cascade = CascadeType.ALL,
    orphanRemoval = true
  )
  private List<Volume> volumes;

  public Content(
    String title,
    String description,
    Publisher publisher,
    Author author,
    String thumbnailUrl
  ) {
    this.title = title;
    this.description = description;
    this.publisher = publisher;
    this.author = author;
    this.thumbnailUrl = thumbnailUrl;
  }
}
