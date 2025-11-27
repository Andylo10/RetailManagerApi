package com.example.retailmanager.service;

import com.example.retailmanager.dto.SaleItemRequest;
import com.example.retailmanager.dto.SaleRequest;
import com.example.retailmanager.model.*;
import com.example.retailmanager.repository.ItemRepository;
import com.example.retailmanager.repository.SaleRepository;
import com.example.retailmanager.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final StoreRepository storeRepository;
    private final ItemRepository itemRepository;

    public SaleService(SaleRepository saleRepository,
                       StoreRepository storeRepository,
                       ItemRepository itemRepository) {
        this.saleRepository = saleRepository;
        this.storeRepository = storeRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional
    public Sale createSale(SaleRequest request) {
        Store store = storeRepository.findById(request.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found"));

        Sale sale = new Sale();
        sale.setStore(store);
        sale.setRegisteredAt(LocalDateTime.now());

        List<SaleDetail> details = new ArrayList<>();
        double total = 0.0;

        for (SaleItemRequest itemReq : request.getItems()) {
            Item item = itemRepository.findById(itemReq.getItemId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));

            SaleDetail detail = new SaleDetail();
            SaleDetailId id = new SaleDetailId();
            detail.setSale(sale);
            detail.setItem(item);
            detail.setQuantity(itemReq.getQuantity());
            double price = itemReq.getPriceEach() != null ? itemReq.getPriceEach() : item.getUnitPrice();
            detail.setPriceEach(price);
            double lineTotal = detail.getQuantity() * price;
            detail.setLineTotal(lineTotal);
            total += lineTotal;

            details.add(detail);
        }

        sale.setGrandTotal(total);
        sale.setDetails(details);

        // Set composite IDs after sale is persisted
        Sale saved = saleRepository.save(sale);
        for (SaleDetail d : saved.getDetails()) {
            SaleDetailId id = new SaleDetailId(saved.getTransactionId(), d.getItem().getItemId());
            d.setId(id);
        }

        return saved;
    }

    public List<Sale> findAll() {
        return saleRepository.findAll();
    }
}
