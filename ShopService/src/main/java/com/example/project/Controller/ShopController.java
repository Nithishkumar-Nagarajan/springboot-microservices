package com.example.project.Controller;

import com.example.project.entity.Shop;
import com.example.project.service.ShopService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop")
public class ShopController {

    @Autowired
    private ShopService service;

    @PostMapping("/saveAll")
    public List<Shop> saveShop(@RequestBody List<Shop> shop) {
        return service.saveShop(shop);
    }

    @GetMapping("/all")
    public List<Shop> getAllShops() {
        return service.getAllShops();
    }

    @GetMapping("/{id}")
    public Shop getShopById(@PathVariable Long id) {
        return service.getShopById(id);
    }

    @PutMapping("/update")
    public String updateShop(@RequestBody Shop shop) {
        return service.updateShop(shop);
    }

    @DeleteMapping("/{id}")
    public String deleteShop(@PathVariable Long id) {
        return service.deleteShop(id);
    }
}