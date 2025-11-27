package com.example.retailmanager.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleDetailId implements Serializable {

    private Long saleId;
    private Long itemId;
}
