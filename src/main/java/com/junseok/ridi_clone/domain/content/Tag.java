package com.junseok.ridi_clone.domain.content;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(
  name = "tag",
  uniqueConstraints = @UniqueConstraint(columnNames = { "name" })
)
public class Tag extends BaseEntity {

  @Column(nullable = false, unique = true)
  private String name;
}
