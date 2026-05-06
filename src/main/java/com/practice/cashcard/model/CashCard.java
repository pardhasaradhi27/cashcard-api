package com.practice.cashcard.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CashCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ownerName;
    private Double balance;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "cashCard", cascade = CascadeType.ALL)
    private List<Transaction> transactions;

    @PrePersist
    public void beforeCreate(){
        this.createdAt = LocalDateTime.now();
    }
}
