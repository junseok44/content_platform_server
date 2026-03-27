package com.junseok.ridi_clone.infrastructure.persistence.purchase;

import com.junseok.ridi_clone.domain.purchase.PaymentRecord;
import com.junseok.ridi_clone.domain.purchase.PaymentStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRecordRepository
  extends JpaRepository<PaymentRecord, Long> {

  List<PaymentRecord> findTop20ByStatusAndRetryCountLessThan(
    PaymentStatus status,
    int maxRetryCount
  );
}

