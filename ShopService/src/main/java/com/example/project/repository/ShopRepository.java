package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.project.entity.Shop;

public interface ShopRepository
        extends JpaRepository<Shop, Long> {

}