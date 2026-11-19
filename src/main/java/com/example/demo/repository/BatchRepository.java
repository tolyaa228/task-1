package com.example.demo.repository;


import com.example.demo.model.Batch;

public interface BatchRepository {

    public Batch findById(Long id);

    public void addBatch(Long id, Batch batch);
}
