package com.junseok.ridi_clone.domain.library;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import com.junseok.ridi_clone.domain.content.Volume;
import com.junseok.ridi_clone.domain.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
  name = "view_record",
  uniqueConstraints = @UniqueConstraint(
    columnNames = { "user_id", "volume_id" }
  )
)
@NoArgsConstructor
@Getter
public class ViewRecord extends BaseEntity {

  private LocalDateTime viewDate;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "volume_id", nullable = false)
  private Volume volume;

  @Column(nullable = false)
  private Integer percentageRead;
}
