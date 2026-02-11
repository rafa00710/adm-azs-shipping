package com.adm_azs_shipping.AZShip.repository;

import com.adm_azs_shipping.AZShip.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
