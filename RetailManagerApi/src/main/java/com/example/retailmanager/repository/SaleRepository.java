package com.example.retailmanager.repository;

import com.example.retailmanager.model.Sale;
import com.example.retailmanager.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByStoreAndRegisteredAtBetween(Store store, LocalDateTime start, LocalDateTime end);

    @Query("SELECT sd.item.itemId AS itemId, " +
           "sd.item.itemName AS itemName, " +
           "SUM(sd.quantity) AS totalQuantity " +
           "FROM SaleDetail sd " +
           "GROUP BY sd.item.itemId, sd.item.itemName " +
           "ORDER BY SUM(sd.quantity) DESC")
    List<TopItemView> findTopItems();

    interface TopItemView {
        Long getItemId();
        String getItemName();
        Long getTotalQuantity();
    }
}
