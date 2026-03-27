package com.junseok.ridi_clone.infrastructure.persistence.content;

import com.junseok.ridi_clone.domain.purchase.BundleContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BundleContentRepository
  extends JpaRepository<BundleContent, Long> {}
