package com.example.retailmanager.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleItemRequest {
    private Long itemId;
    private Integer quantity;
    private Double priceEach;
}
