package com.example.retailmanager.controller;

import com.example.retailmanager.model.Store;
import com.example.retailmanager.service.StoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping
    public List<Store> getAll() {
        return storeService.findAll();
    }

    @PostMapping
    public Store create(@RequestBody Store store) {
        return storeService.create(store);
    }
}
