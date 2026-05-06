package com.practice.cashcard.service;

import com.practice.cashcard.dto.TransactionDTO;
import com.practice.cashcard.model.Transaction;
import com.practice.cashcard.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;


    public List<TransactionDTO> getTransactions(Long id){
        return transactionRepository.findByCashCardId(id).stream()
                .map(t -> new TransactionDTO(t.getType(), t.getAmount(), t.getTimestamp()))
                .toList();
    }
}
