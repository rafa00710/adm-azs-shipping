package com.adm_azs_shipping.AZShip.service;

import com.adm_azs_shipping.AZShip.entity.Customer;
import com.adm_azs_shipping.AZShip.repository.CustomerRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer register(Customer customer){
        return customerRepository.save(customer);
    }

    public void remove(Long id) {
        customerRepository.deleteById(id);
    }

    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

    public Customer update(Long id, Customer customerUpdate){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Customer not found"));

        customer.setName(customerUpdate.getName());
        customer.setEmail(customerUpdate.getEmail());

        return customerRepository.save(customer);
    }

}
