package com.example.retailmanager.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transaction_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleDetail {

    @EmbeddedId
    private SaleDetailId id;

    @ManyToOne
    @MapsId("saleId")
    @JoinColumn(name = "transaction_id")
    private Sale sale;

    @ManyToOne
    @MapsId("itemId")
    @JoinColumn(name = "item_id")
    private Item item;

    private Integer quantity;

    private Double priceEach;

    private Double lineTotal;
}
