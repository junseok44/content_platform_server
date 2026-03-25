package com.junseok.ridi_clone.infrastructure.persistence.content;

import com.junseok.ridi_clone.domain.purchase.SingleContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SingleContentRepository
  extends JpaRepository<SingleContent, Long> {}
