package com.info.customer.repo;


import com.info.customer.CustomerApplication;
import com.info.customer.entity.Customers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customers, Long> {
    Optional<Customers> getByMobile(String mobile);
}
