package com.junseok.ridi_clone.infrastructure.persistence.user;

import com.junseok.ridi_clone.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {}
