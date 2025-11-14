package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.CustomerRepository;
import com.fullstack.vo.Order;
import com.fullstack.vo.Product;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;

    private final OrderClient orderClient;

    private final ProductClient productClient;


    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public ResponseVO findById(long custId) {

        ResponseVO responseVO = new ResponseVO();


        Customer customer = customerRepository.findById(custId).orElseThrow(() -> new RecordNotFoundException("Customer #ID Does Not Exist"));

        responseVO.setCustomer(customer);

        Product product = productClient.findById(customer.getProductId());

        responseVO.setProduct(product);

        Order order = orderClient.findById(customer.getOrderId());

        responseVO.setOrder(order);

        return responseVO;
    }

    @Override
    public boolean signIn(String custEmailId, String custPassword) {


        return customerRepository.findByCustEmailIdAndCustPassword(custEmailId, custPassword) != null;
    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer update(long custId, Customer customer) {

        Customer customer1 = findById(custId).getCustomer();

        customer1.setCustName(customer.getCustName());

        customer1.setCustAddress(customer.getCustAddress());

        customer1.setCustContactNumber(customer.getCustContactNumber());

        customer1.setCustEmailId(customer.getCustEmailId());

        customer1.setCustPassword(customer.getCustPassword());

        customer1.setCustDOB(customer.getCustDOB());


        return customerRepository.save(customer1);
    }

    @Override
    public Customer changeAddress(long custId, String custAddress) {

        Customer customer = findById(custId).getCustomer();

        customer.setCustAddress(custAddress);

        return customerRepository.save(customer);
    }

    @Override
    public void deleteById(long custId) {

        customerRepository.deleteById(custId);
    }

    @Override
    public List<Customer> findByName(String custName) {
        return customerRepository.findByCustName(custName);
    }
}
