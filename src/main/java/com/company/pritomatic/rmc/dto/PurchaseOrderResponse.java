package com.company.pritomatic.rmc.dto;

import java.time.LocalDateTime;

import com.company.pritomatic.rmc.entity.PurchaseOrder;
import com.company.pritomatic.rmc.entity.PurchaseOrderType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseOrderResponse {

    private Long id;
    private String plantName;
    private PurchaseOrderType type;
    private String quotationPoNumber;
    private PurchaseOrderAttachmentResponse attachment;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PurchaseOrderResponse from(PurchaseOrder purchaseOrder) {

        return PurchaseOrderResponse.builder()
                .id(purchaseOrder.getId())
                .plantName(purchaseOrder.getPlantName())
                .type(purchaseOrder.getType())
                .quotationPoNumber(purchaseOrder.getQuotationPoNumber())
                .attachment(PurchaseOrderAttachmentResponse.from(purchaseOrder.getAttachment()))
                .createdAt(purchaseOrder.getCreatedAt())
                .updatedAt(purchaseOrder.getUpdatedAt())
                .build();
    }
}
