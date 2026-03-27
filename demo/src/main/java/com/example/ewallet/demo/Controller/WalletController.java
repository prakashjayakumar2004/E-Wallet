package com.example.ewallet.demo.Controller;

import com.example.ewallet.demo.Entity.Wallet;
import com.example.ewallet.demo.Repository.WalletRepository;
import com.example.ewallet.demo.Service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {
    @Autowired
    private WalletService walletService;

    @PostMapping("/create/{userId}")
    public Wallet addWalletInfo(@PathVariable Long userId,@RequestBody Wallet wallet){
        return walletService.addWalletInfo(userId, wallet);
    }

    @GetMapping
    public List<Wallet> getWalletInfo(){
        return walletService.getWalletInfo();
    }

    @DeleteMapping("/{id}")
    public void deleteWalletInfo(@PathVariable Long id){
        walletService.deleteWalletInfo(id);
    }
}
