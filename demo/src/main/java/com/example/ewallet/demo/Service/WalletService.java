package com.example.ewallet.demo.Service;

import com.example.ewallet.demo.Entity.User;
import com.example.ewallet.demo.Entity.Wallet;
import com.example.ewallet.demo.Repository.UserRepository;
import com.example.ewallet.demo.Repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;
    @Autowired
    private UserRepository userRepository;

    public Wallet addWalletInfo(Long userId, Wallet wallet){
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException(
                "User not found"
        ));
        wallet.setUser(user);
        return walletRepository.save(wallet);
    }

    public List<Wallet> getWalletInfo(){
        return walletRepository.findAll();
    }

    public void deleteWalletInfo(Long id){
        walletRepository.deleteById(id);
    }

}
