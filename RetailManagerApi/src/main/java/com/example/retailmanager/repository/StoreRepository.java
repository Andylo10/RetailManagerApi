package com.example.retailmanager.repository;

import com.example.retailmanager.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {
}
