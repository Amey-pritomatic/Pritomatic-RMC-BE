package com.company.pritomatic.rmc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.pritomatic.rmc.entity.PurchaseOrderAttachment;

@Repository
public interface PurchaseOrderAttachmentRepository extends JpaRepository<PurchaseOrderAttachment, Long> {
}
