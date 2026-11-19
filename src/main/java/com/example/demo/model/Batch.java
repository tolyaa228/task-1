package com.example.demo.model;

import java.time.Instant;

public class Batch {

    private Long id;
    private String productName;
    private int quantity;
    private Instant receivedAt;
    private Instant expireAt;
    private BatchStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public Batch(Long id, String productName, int quantity, Instant receivedAt, BatchStatus status, Instant expireAt) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.receivedAt = receivedAt;
        this.status = status;
        this.expireAt = expireAt;
    }

    public void setReceivedAt(Instant receivedAt) {
        this.receivedAt = receivedAt;
    }

    public Instant getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(Instant expireAt) {
        this.expireAt = expireAt;
    }

    public BatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchStatus status) {
        this.status = status;
    }
}
