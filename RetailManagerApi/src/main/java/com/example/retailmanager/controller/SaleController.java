package com.example.retailmanager.controller;

import com.example.retailmanager.dto.SaleRequest;
import com.example.retailmanager.model.Sale;
import com.example.retailmanager.service.SaleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @GetMapping
    public List<Sale> getAll() {
        return saleService.findAll();
    }

    @PostMapping
    public Sale create(@RequestBody SaleRequest request) {
        return saleService.createSale(request);
    }
}
