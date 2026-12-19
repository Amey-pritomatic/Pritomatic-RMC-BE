package com.company.pritomatic.rmc.dto;

import java.time.LocalDateTime;

import com.company.pritomatic.rmc.entity.AttachmentStatus;
import com.company.pritomatic.rmc.entity.PurchaseOrderAttachment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseOrderAttachmentResponse {

    private Long id;
    private Long uploadedBy;
    private String originalFileName;
    private String s3Bucket;
    private String s3Key;
    private String contentType;
    private Long sizeInBytes;
    private AttachmentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PurchaseOrderAttachmentResponse from(PurchaseOrderAttachment attachment) {

        if (attachment == null) {
            return null;
        }

        return PurchaseOrderAttachmentResponse.builder()
                .id(attachment.getId())
                .uploadedBy(attachment.getUploadedBy())
                .originalFileName(attachment.getOriginalFileName())
                .s3Bucket(attachment.getS3Bucket())
                .s3Key(attachment.getS3Key())
                .contentType(attachment.getContentType())
                .sizeInBytes(attachment.getSizeInBytes())
                .status(attachment.getStatus())
                .createdAt(attachment.getCreatedAt())
                .updatedAt(attachment.getUpdatedAt())
                .build();
    }
}
