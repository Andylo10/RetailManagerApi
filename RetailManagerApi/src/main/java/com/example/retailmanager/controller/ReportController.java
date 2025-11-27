package com.example.retailmanager.controller;

import com.example.retailmanager.model.Sale;
import com.example.retailmanager.model.Store;
import com.example.retailmanager.repository.SaleRepository;
import com.example.retailmanager.repository.StoreRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final SaleRepository saleRepository;
    private final StoreRepository storeRepository;

    public ReportController(SaleRepository saleRepository, StoreRepository storeRepository) {
        this.saleRepository = saleRepository;
        this.storeRepository = storeRepository;
    }

    @GetMapping("/store-sales")
    public List<Sale> getStoreSales(
            @RequestParam("store_id") Long storeId,
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new RuntimeException("Store not found"));
        return saleRepository.findByStoreAndRegisteredAtBetween(store, start, end);
    }

    @GetMapping("/best-items")
    public List<SaleRepository.TopItemView> getBestItems(@RequestParam(name = "max", defaultValue = "5") int max) {
        List<SaleRepository.TopItemView> all = saleRepository.findTopItems();
        if (max >= all.size()) {
            return all;
        }
        return all.subList(0, max);
    }
}
