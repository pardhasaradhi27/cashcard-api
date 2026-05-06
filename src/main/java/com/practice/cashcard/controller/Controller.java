package com.practice.cashcard.controller;

import com.practice.cashcard.dto.CashCardDTO;
import com.practice.cashcard.dto.CreateCashCardDTO;
import com.practice.cashcard.dto.TransactionDTO;
import com.practice.cashcard.dto.UpdateCashCardDTO;
import com.practice.cashcard.exception.ResourceNotFoundException;
import com.practice.cashcard.model.CashCard;
import com.practice.cashcard.model.Transaction;
import com.practice.cashcard.response.ApiResponse;
import com.practice.cashcard.service.CashCardService;
import com.practice.cashcard.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    private CashCardService cashCardService;

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/cashcards")
    public ResponseEntity<ApiResponse<CashCardDTO>> createCashCard(@RequestBody CreateCashCardDTO data){
        CashCardDTO response = cashCardService.createCashCard(data);
        return ResponseEntity.created(URI.create("/cashcards/"+response.getId())).body(
                new ApiResponse<>(
                        true,
                        "CashCard created successfully",
                        201,
                        response
                )
        );
    }

    @GetMapping("/cashcards")
    public ResponseEntity<ApiResponse<List<CashCardDTO>>> getCashCards(){
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Cash Cards Retrieved",
                200,
                cashCardService.getAllCashCards()
        ));
    }

    @GetMapping("/cashcards/{id}")
    public ResponseEntity<ApiResponse<CashCardDTO>> getCashCard(@PathVariable Long id){
        try{
            CashCardDTO response = cashCardService.getCashCard(id);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "CashCard Retrieved",
                    200,
                    response
            ));
        }catch(ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(
                    false,
                    e.getMessage(),
                    404,
                    null
            ));
        }
    }

    @PostMapping("/cashcards/{id}/deposit")
    public ResponseEntity<ApiResponse<CashCardDTO>> deposit(@PathVariable Long id, @RequestBody UpdateCashCardDTO amount){
        try{
            return ResponseEntity.ok().body(new ApiResponse<>(
                    true,
                    "Deposit Successful",
                    200,
                    cashCardService.deposit(id, amount)
            ));
        }catch(ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(
                    false,
                    e.getMessage(),
                    404,
                    null
            ));
        }

    }

    @PostMapping("/cashcards/{id}/withdraw")
    public ResponseEntity<ApiResponse<CashCardDTO>> withdraw(@PathVariable Long id, @RequestBody UpdateCashCardDTO amount){
        try{
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Withdraw Successful",
                    200,
                    cashCardService.withdraw(id, amount)
            ));
        }catch(ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(
                    false,
                    e.getMessage(),
                    402,
                    null
            ));
        }
    }

    @GetMapping("/cashcards/{id}/transactions")
    public ResponseEntity<ApiResponse<List<TransactionDTO>>> getTransactions(@PathVariable Long id){
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Transactions retrieved",
                200,
                transactionService.getTransactions(id)
        ));
    }

    @DeleteMapping("/cashcards/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable Long id){
        cashCardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
