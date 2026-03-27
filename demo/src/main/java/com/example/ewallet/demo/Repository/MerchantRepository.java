package com.example.ewallet.demo.Repository;

import com.example.ewallet.demo.Entity.Merchants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends JpaRepository<Merchants, Long> {
}
