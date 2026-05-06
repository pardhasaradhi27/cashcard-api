package com.practice.cashcard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCashCardDTO {
    private String ownerName;
    private Double balance;
}
