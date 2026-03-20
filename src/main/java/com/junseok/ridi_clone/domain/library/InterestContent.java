package com.junseok.ridi_clone.domain.library;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.content.Content;
import com.junseok.ridi_clone.domain.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
  name = "interest_content",
  uniqueConstraints = {
    @UniqueConstraint(columnNames = { "user_id", "content_id" }),
  }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class InterestContent extends BaseEntity {

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "content_id", nullable = false)
  private Content content;

  private boolean notificationEnabled = true;
}
