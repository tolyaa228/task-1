package com.example.demo.repository;

import com.example.demo.model.Batch;

import java.util.HashMap;
import java.util.Map;

public class InMemoryBatchRepository implements BatchRepository {

    private Map<Long, Batch> inMemory= new HashMap<>();

    public Batch findById(Long id) {
        return inMemory.get(id);
    }

    public void addBatch(Long id, Batch batch) {
        inMemory.put(id, batch);
    }
}
