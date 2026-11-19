package com.example.demo.controller;

import com.example.demo.dto.BatchResponse;
import com.example.demo.model.Batch;
import com.example.demo.service.WarehouseService;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api")
public class BatchController {

    private final WarehouseService service;

    public BatchController(WarehouseService service) {
        this.service = service;
    }

    @PostMapping("/batches")
    public HttpResponse addBatch(@RequestBody Batch batch) {
        return null;
    }

    @PostMapping("/items")
    public BatchResponse addItem(@PathVariable Long id, @RequestParam int qty) {
        Batch batch = service.sell(id, qty);
        return new BatchResponse(
                batch.getId(),
                batch.getProductName(),
                batch.getQuantity(),
                batch.getExpireAt(),
                batch.getReceivedAt(),
                batch.getStatus().value()
                );
    }
}
