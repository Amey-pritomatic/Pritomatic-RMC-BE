package com.company.pritomatic.rmc.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.company.pritomatic.rmc.entity.PurchaseOrder;
import com.company.pritomatic.rmc.entity.PurchaseOrderAttachment;
import com.company.pritomatic.rmc.entity.PurchaseOrderType;
import com.company.pritomatic.rmc.repository.PurchaseOrderRepository;

@Service
public class PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final PurchaseOrderAttachmentService attachmentService;
    private final UsersService usersService;

    public PurchaseOrderService(
            PurchaseOrderRepository purchaseOrderRepository,
            PurchaseOrderAttachmentService attachmentService,
            UsersService usersService) {

        this.purchaseOrderRepository = purchaseOrderRepository;
        this.attachmentService = attachmentService;
        this.usersService = usersService;
    }

    // Create Purchase Order - uploads the attachment to S3 first (if given)
    // and links its metadata row; with no file, attachment stays null
    @Transactional
    public PurchaseOrder createPurchaseOrder(
            String plantName,
            PurchaseOrderType type,
            String quotationPoNumber,
            Long uploadedBy,
            MultipartFile file) {

        if (purchaseOrderRepository.existsByQuotationPoNumber(quotationPoNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Quotation/PO number already exists: " + quotationPoNumber);
        }

        PurchaseOrderAttachment attachment = null;

        if (file != null && !file.isEmpty()) {

            // Validates the uploader exists before touching S3
            usersService.getUserById(uploadedBy);

            attachment = attachmentService.uploadAndSaveAttachment(file, uploadedBy);
        }

        LocalDateTime now = LocalDateTime.now();

        PurchaseOrder purchaseOrder = PurchaseOrder.builder()
                .plantName(plantName)
                .type(type)
                .quotationPoNumber(quotationPoNumber)
                .attachment(attachment)
                .createdAt(now)
                .updatedAt(now)
                .build();

        return purchaseOrderRepository.save(purchaseOrder);
    }

    // Get All Purchase Orders
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepository.findAll();
    }

    // Get Purchase Order By ID
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Purchase order not found with ID: " + id));
    }
}
