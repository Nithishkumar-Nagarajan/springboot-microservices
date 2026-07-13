package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {

}