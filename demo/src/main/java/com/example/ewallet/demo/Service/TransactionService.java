package com.example.ewallet.demo.Service;

import com.example.ewallet.demo.DTO.TransactionResponse;
import com.example.ewallet.demo.Entity.Merchants;
import com.example.ewallet.demo.Entity.Transaction;
import com.example.ewallet.demo.Entity.User;
import com.example.ewallet.demo.Entity.Wallet;
import com.example.ewallet.demo.Repository.TransactionRepository;
import com.example.ewallet.demo.Repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ewallet.demo.Repository.MerchantRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private WalletRepository walletRepository;
    @Autowired
    private MerchantRepository merchantRepository;

    public TransactionResponse makePayment(String pin,Long userId, Long merchantId,BigDecimal amount) {
        Merchants merchants = merchantRepository.findById(merchantId).orElseThrow(()-> new RuntimeException("Merchant not found"));

        BigDecimal fee = amount.multiply(BigDecimal.valueOf(0.010));
        merchants.setBalance(merchants.getBalance().add(amount).subtract(fee));

        Wallet walletUser = walletRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));

        if(!walletUser.getUpiPin().equals(pin)){
            throw new RuntimeException("Wrong pin");
        }

        if(walletUser.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient balance");
        }

        walletUser.setBalance(walletUser.getBalance().subtract(amount));
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setFee(fee);
        transaction.setMerchants(merchants);
        transaction.setWallet(walletUser);
        transaction.setStatus("SUCCESS");

        transactionRepository.save(transaction);

        return mapToDto(transaction);
    }

    public TransactionResponse mapToDto(Transaction transaction){
        TransactionResponse dto = new TransactionResponse();

        dto.setMerchantId(transaction.getMerchants().getId());
        dto.setUserId(transaction.getWallet().getUser().getId());
        dto.setAmount(transaction.getAmount());
        dto.setFees(transaction.getFee());
        dto.setStatus(transaction.getStatus());
        dto.setWalletId(transaction.getWallet().getId());
        dto.setMerchantName(transaction.getMerchants().getName());
        dto.setUserName(transaction.getWallet().getUser().getName());

        return dto;
    }

    public List<TransactionResponse> getTransactions(){
        List<Transaction> transactions = transactionRepository.findAll();
        return transactions.stream().map(this::mapToDto).toList();
    }

    public List<TransactionResponse> getTransactionByUser(String pin, Long userId){

        Wallet walletUser = walletRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        List<Transaction> transactions = transactionRepository.findByWallet_User_Id(userId);

        if(!walletUser.getUpiPin().equals(pin)){
            throw new RuntimeException("Pin Incorrect");
        }
        return transactions.stream()
                .map(this::mapToDto)
                .toList();
    }
}

