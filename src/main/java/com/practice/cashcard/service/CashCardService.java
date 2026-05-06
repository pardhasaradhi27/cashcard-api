package com.practice.cashcard.service;

import com.practice.cashcard.dto.CashCardDTO;
import com.practice.cashcard.dto.CreateCashCardDTO;
import com.practice.cashcard.dto.UpdateCashCardDTO;
import com.practice.cashcard.exception.ResourceNotFoundException;
import com.practice.cashcard.model.CashCard;
import com.practice.cashcard.model.Transaction;
import com.practice.cashcard.repository.CashCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CashCardService {

    @Autowired
    private CashCardRepository cashCardRepository;


    public CashCardDTO createCashCard(CreateCashCardDTO data){
        CashCard cashCard = new CashCard();
        cashCard.setOwnerName(data.getOwnerName());
        cashCard.setBalance(data.getBalance());

        CashCard saved = cashCardRepository.save(cashCard);
        return new CashCardDTO(saved.getId(), saved.getOwnerName(), saved.getBalance());
    }

    public List<CashCardDTO> getAllCashCards(){
        return cashCardRepository.findAll().stream()
                .map(cc -> new CashCardDTO(cc.getId(), cc.getOwnerName(), cc.getBalance()))
                .toList();
    }

    public CashCardDTO getCashCard(Long id) throws ResourceNotFoundException {
        CashCard cc = cashCardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("CashCard is not found with ID: "+id));
        return new CashCardDTO(cc.getId(), cc.getOwnerName(), cc.getBalance());
    }

    public CashCardDTO deposit(Long id, UpdateCashCardDTO amount) throws ResourceNotFoundException{
        CashCard cc = cashCardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No CashCard with ID: "+id));
        cc.setBalance(cc.getBalance() + amount.getAmount());
        Transaction t = new Transaction();
        t.setAmount(amount.getAmount());
        t.setType("DEPOSIT");
        t.setCashCard(cc);
        cc.getTransactions().add(t);
        CashCard saved = cashCardRepository.save(cc);

        return new CashCardDTO(saved.getId(), saved.getOwnerName(), saved.getBalance());
    }

    public CashCardDTO withdraw(Long id, UpdateCashCardDTO amount) throws ResourceNotFoundException{
        CashCard cc = cashCardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No Cashcard with ID: "+id));
        cc.setBalance(cc.getBalance() - amount.getAmount());
        Transaction t = new Transaction();
        t.setCashCard(cc);
        t.setType("WITHDRAW");
        t.setAmount(amount.getAmount());
        CashCard saved = cashCardRepository.save(cc);

        return new CashCardDTO(saved.getId(), saved.getOwnerName(), saved.getBalance());

    }

    public void delete(Long id){
        cashCardRepository.deleteById(id);
    }
}
