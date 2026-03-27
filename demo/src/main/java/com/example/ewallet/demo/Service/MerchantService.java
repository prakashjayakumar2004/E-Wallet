package com.example.ewallet.demo.Service;

import com.example.ewallet.demo.Entity.Merchants;
import com.example.ewallet.demo.Repository.MerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MerchantService {
    @Autowired
    private MerchantRepository merchantRepository;

    public Merchants getMerchant(Long id){
        return merchantRepository.findById(id).orElseThrow(()-> new RuntimeException("Merchant not found"));
    }

    public List<Merchants> getMerchants(){
        return merchantRepository.findAll();
    }
    public Merchants addMerchant(Merchants merchants){
        return merchantRepository.save(merchants);
    }

    public void deleteMerchant(Long id){
        merchantRepository.deleteById(id);
    }
}
