package com.example.ewallet.demo.Controller;

import com.example.ewallet.demo.Entity.Merchants;
import com.example.ewallet.demo.Repository.MerchantRepository;
import com.example.ewallet.demo.Service.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
public class MerchantsController {
    @Autowired
    private MerchantService merchantService;

    @GetMapping("/{id}")
    public Merchants getMerchant(@PathVariable Long id){
        return merchantService.getMerchant(id);
    }

    @GetMapping
    public List<Merchants> getMerchants(){
        return merchantService.getMerchants();
    }
    @PostMapping("/create")
    public Merchants addMerchant(@RequestBody Merchants merchants){
        return merchantService.addMerchant(merchants);
    }

    @DeleteMapping("/{id}")
    public void deleteMerchant(Long id){
        merchantService.deleteMerchant(id);
    }
}
