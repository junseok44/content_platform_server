package com.junseok.ridi_clone.domain.content;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(
  name = "publisher",
  uniqueConstraints = @UniqueConstraint(columnNames = { "name" })
)
public class Publisher extends BaseEntity {

  private String name;
}
