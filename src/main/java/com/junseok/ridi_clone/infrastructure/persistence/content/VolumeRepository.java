package com.junseok.ridi_clone.infrastructure.persistence.content;

import com.junseok.ridi_clone.domain.content.Volume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VolumeRepository extends JpaRepository<Volume, Long> {}
