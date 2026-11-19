package com.example.demo.service;

import com.example.demo.exception.ConflictException;
import com.example.demo.model.Batch;
import com.example.demo.model.BatchStatus;
import com.example.demo.repository.BatchRepository;
import com.example.demo.repository.InMemoryBatchRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class WarehouseService {

    BatchRepository repo = new InMemoryBatchRepository();

    public void addBatch(Long id, String productName, int quantity, Instant receivedAt, BatchStatus status, Instant expireAt) {
        Batch batch = new Batch(id, productName, quantity, receivedAt, status, expireAt);
        repo.addBatch(batch);
    }

    public Batch sell(Long id, int qty) {
        Batch b = repo.findById(id);
        if (b.getStatus() != BatchStatus.ACTIVE) throw new ConflictException("конфликт");
        if (b.getExpireAt().isBefore(Instant.now())) throw new ConflictException("конфликт");
        if (b.getQuantity() < qty) throw new ConflictException("конфликт");
        b.setQuantity((b.getQuantity() - qty));
        if (b.getQuantity() == 0) b.setStatus(BatchStatus.SOLD_OUT);
        return b;
    }
}
