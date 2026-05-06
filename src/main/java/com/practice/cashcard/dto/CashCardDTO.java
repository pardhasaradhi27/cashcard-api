package com.practice.cashcard.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CashCardDTO {
    private Long id;
    private String ownerName;
    private Double balance;
}
