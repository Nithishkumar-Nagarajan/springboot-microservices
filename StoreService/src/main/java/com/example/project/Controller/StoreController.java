package com.example.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.project.entity.Store;
import com.example.project.service.StoreService;

@RestController
@RequestMapping("/store")
public class StoreController {

    @Autowired
    private StoreService service;

    @PostMapping("/saveAll")
    public String saveAll(@RequestBody List<Store> employees) {
        return service.saveAll(employees);
    }
    @GetMapping("/all")
    public List<Store> getAllStore() {
        return service.getAllStore();
    }

    @GetMapping("/{id}")
    public Store getStore(@PathVariable Long id) {
        return service.getStore(id);
    }

    @PutMapping("/update")
    public String updateStore(@RequestBody Store store) {
        return service.updateStore(store);
    }

    @DeleteMapping("/{id}")
    public String deleteStore(@PathVariable Long id) {
        return service.deleteStore(id);
    }
}