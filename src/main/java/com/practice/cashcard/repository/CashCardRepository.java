package com.practice.cashcard.repository;

import com.practice.cashcard.model.CashCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CashCardRepository extends JpaRepository<CashCard, Long> {
}
