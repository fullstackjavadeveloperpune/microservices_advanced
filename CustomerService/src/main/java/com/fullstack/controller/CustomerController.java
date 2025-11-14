package com.fullstack.controller;

import com.fullstack.entity.Customer;
import com.fullstack.service.ICustomerService;
import com.fullstack.vo.ResponseVO;
import jakarta.validation.Valid;
import jakarta.ws.rs.DELETE;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.template.TemplateLocation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;


@RestController
@RequestMapping("/customers")
@Slf4j
@RequiredArgsConstructor
public class CustomerController {

    private final ICustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customer> save(@Valid @RequestBody Customer customer) {

        log.info("@Trying to save data for Customer: " + customer.getCustName());
        return new ResponseEntity<>(customerService.save(customer), HttpStatus.CREATED);

    }

    @GetMapping("/signin/{custEmailId}/{custPassword}")
    public ResponseEntity<Boolean> signIn(@PathVariable String custEmailId, @PathVariable String custPassword) {
        return new ResponseEntity<>(customerService.signIn(custEmailId, custPassword), HttpStatus.OK);

    }

    //sort by name
    @GetMapping("/sortbyname")
    public ResponseEntity<List<Customer>> sortByName() {
        return new ResponseEntity<>(customerService.findAll().stream().sorted(Comparator.comparing(Customer::getCustName)).toList(), HttpStatus.OK);
    }


    // filter by address

    @GetMapping("/searchbyaddress/{custAddress}")
    public ResponseEntity<List<Customer>> serachByAddress(@PathVariable String custAddress) {

        return new ResponseEntity<>(customerService.findAll().stream().filter(cust -> cust.getCustAddress().equalsIgnoreCase(custAddress)).toList(), HttpStatus.OK);
    }

    @GetMapping("/findbyid/{custId}")
    public ResponseEntity<ResponseVO> findById(@PathVariable long custId) {
        return new ResponseEntity<>(customerService.findById(custId), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Customer>> findAll() {
        return new ResponseEntity<>(customerService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/findbyname/{custName}")
    public ResponseEntity<List<Customer>> findByName(@PathVariable String custName) {
        return new ResponseEntity<>(customerService.findByName(custName), HttpStatus.OK);
    }

    @PutMapping("/update/{custId}")
    public ResponseEntity<Customer> update(@PathVariable long custId, @Valid @RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.update(custId, customer), HttpStatus.CREATED);
    }

    @PatchMapping("/changeaddress/{custId}/{custAddress}")
    public ResponseEntity<Customer> changeAddress(@PathVariable long custId, @PathVariable String custAddress) {
        return new ResponseEntity<>(customerService.changeAddress(custId, custAddress), HttpStatus.CREATED);
    }

    @DeleteMapping("/deletebyid/{custId}")
    public ResponseEntity<String> deleteById(@PathVariable long custId) {
        customerService.deleteById(custId);
        return new ResponseEntity<>("Data Deleted Successfully", HttpStatus.OK);
    }
}
