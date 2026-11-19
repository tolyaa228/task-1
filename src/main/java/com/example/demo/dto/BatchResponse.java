package com.example.demo.dto;

import com.example.demo.model.BatchStatus;

import java.time.Instant;

public record BatchResponse (
        Long id,
        String productName,
        int quantity,
        Instant receivedAt,
        Instant expireAt,
        int status
) {}