package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Store;
import com.example.project.repository.StoreRepository;

@Service
public class StoreService {

    @Autowired
    private StoreRepository repository;

    public String saveAll(List<Store> employees) {
        repository.saveAll(employees);
        return "Saved Successfully";
    }

    public List<Store> getAllStore() {
        return repository.findAll();
    }
    public Store getStore(Long id) {
        return repository.findById(id).orElse(null);
    }
    public String updateStore(Store store) {

            repository.save(store);
            return "Store Updated Successfully";
       
    }

    public String deleteStore(Long id) {

            repository.deleteById(id);
            return "Store Deleted Successfully";
        
    }
}