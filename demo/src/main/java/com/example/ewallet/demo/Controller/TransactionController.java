package com.example.ewallet.demo.Controller;

import com.example.ewallet.demo.DTO.TransactionResponse;
import com.example.ewallet.demo.Entity.Transaction;
import com.example.ewallet.demo.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/payment")
    public TransactionResponse makePayment(@RequestParam(value="pin") String pin,@RequestParam(value = "userId") Long userId,
                                           @RequestParam(value="merchantId") Long merchantId,
                                           @RequestParam(value="amount") BigDecimal amount) {
        return transactionService.makePayment(pin,userId, merchantId, amount);
    }

    @GetMapping
    public List<TransactionResponse> getTransactions(){
        return transactionService.getTransactions();
    }

    @PostMapping("/getTransaction")
    public List<TransactionResponse> getTransactionByUser(@RequestParam(value = "pin") String pin,@RequestParam(value = "userId") Long userId){
        return transactionService.getTransactionByUser(pin,userId);
    }
    }
