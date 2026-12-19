package com.company.pritomatic.rmc.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.company.pritomatic.rmc.entity.AttachmentStatus;
import com.company.pritomatic.rmc.entity.PurchaseOrderAttachment;
import com.company.pritomatic.rmc.repository.PurchaseOrderAttachmentRepository;

@Service
public class PurchaseOrderAttachmentService {

    private final PurchaseOrderAttachmentRepository attachmentRepository;
    private final S3Service s3Service;

    public PurchaseOrderAttachmentService(
            PurchaseOrderAttachmentRepository attachmentRepository,
            S3Service s3Service) {

        this.attachmentRepository = attachmentRepository;
        this.s3Service = s3Service;
    }

    // Uploads the file to S3 and records the metadata; the attachment row
    // starts as PENDING so an entry exists even if the upload itself fails
    @Transactional
    public PurchaseOrderAttachment uploadAndSaveAttachment(MultipartFile file, Long uploadedBy) {

        LocalDateTime now = LocalDateTime.now();

        String s3Key = "purchase-orders/" + UUID.randomUUID() + "-" + file.getOriginalFilename();

        PurchaseOrderAttachment attachment = PurchaseOrderAttachment.builder()
                .uploadedBy(uploadedBy)
                .originalFileName(file.getOriginalFilename())
                .s3Bucket(s3Service.getBucketName())
                .s3Key(s3Key)
                .contentType(file.getContentType())
                .sizeInBytes(file.getSize())
                .status(AttachmentStatus.PENDING)
                .createdAt(now)
                .updatedAt(now)
                .build();

        attachment = attachmentRepository.save(attachment);

        try {
            s3Service.upload(s3Key, file);
            attachment.setStatus(AttachmentStatus.UPLOADED);

        } catch (IOException | RuntimeException e) {

            attachment.setStatus(AttachmentStatus.FAILED);
            attachment.setUpdatedAt(LocalDateTime.now());
            attachmentRepository.save(attachment);

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to upload file to S3: " + e.getMessage());
        }

        attachment.setUpdatedAt(LocalDateTime.now());
        return attachmentRepository.save(attachment);
    }
}
