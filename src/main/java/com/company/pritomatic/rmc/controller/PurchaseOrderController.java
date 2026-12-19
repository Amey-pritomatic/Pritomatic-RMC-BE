package com.company.pritomatic.rmc.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.company.pritomatic.rmc.dto.PurchaseOrderResponse;
import com.company.pritomatic.rmc.entity.PurchaseOrder;
import com.company.pritomatic.rmc.entity.PurchaseOrderType;
import com.company.pritomatic.rmc.service.PurchaseOrderService;

@RestController
@RequestMapping("/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    // Create Purchase Order - attachment is optional; when given, it is
    // uploaded to S3 first and its metadata is linked to the purchase order
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PurchaseOrderResponse> createPurchaseOrder(
            @RequestParam String plantName,
            @RequestParam PurchaseOrderType type,
            @RequestParam String quotationPoNumber,
            @RequestParam Long uploadedBy,
            @RequestParam(required = false) MultipartFile file) {

        PurchaseOrder purchaseOrder = purchaseOrderService.createPurchaseOrder(
                plantName, type, quotationPoNumber, uploadedBy, file);

        return new ResponseEntity<>(
                PurchaseOrderResponse.from(purchaseOrder), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderResponse>> getAllPurchaseOrders() {

        List<PurchaseOrderResponse> purchaseOrders = purchaseOrderService.getAllPurchaseOrders()
                .stream()
                .map(PurchaseOrderResponse::from)
                .toList();

        return ResponseEntity.ok(purchaseOrders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderResponse> getPurchaseOrderById(@PathVariable Long id) {

        PurchaseOrder purchaseOrder = purchaseOrderService.getPurchaseOrderById(id);

        return ResponseEntity.ok(PurchaseOrderResponse.from(purchaseOrder));
    }
}
