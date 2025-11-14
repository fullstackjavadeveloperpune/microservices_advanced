package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.vo.ResponseVO;

import java.util.List;
import java.util.Optional;

public interface ICustomerService {


    Customer save(Customer customer);

    ResponseVO findById(long custId);

    boolean signIn(String custEmailId, String custPassword);

    List<Customer> findAll();

    Customer update(long custId, Customer customer);

    Customer changeAddress(long custId, String custAddress);

    void deleteById(long custId);

    List<Customer> findByName(String custName);
}
