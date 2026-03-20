package com.junseok.ridi_clone.domain.user;

import com.junseok.ridi_clone.domain.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "ridi_user")
public class User extends BaseEntity {

  private String name;

  private String email;

  private String password;
}
