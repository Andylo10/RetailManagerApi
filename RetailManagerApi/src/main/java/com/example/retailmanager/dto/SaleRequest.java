package com.example.retailmanager.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleRequest {

    private Long storeId;
    private List<SaleItemRequest> items;
}
