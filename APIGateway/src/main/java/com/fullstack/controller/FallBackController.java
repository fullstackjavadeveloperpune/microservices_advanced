package com.fullstack.controller;

import org.apache.http.protocol.HTTP;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class FallBackController {

    @GetMapping("/customerfallback")
    public ResponseEntity<String> customerFallBack() {
        return new ResponseEntity<>("Customer Service is Down Please Wait!!!!!!!", HttpStatus.OK);
    }

    @GetMapping("/productfallback")
    public ResponseEntity<String> productFallBack() {
        return new ResponseEntity<>("Product Service is Down Please Wait!!!!!!!", HttpStatus.OK);
    }

    @GetMapping("/orderfallback")
    public ResponseEntity<String> orderFallBack() {
        return new ResponseEntity<>("Order Service is Down Please Wait!!!!!!!", HttpStatus.OK);
    }

    @GetMapping("/ping")
    public ResponseEntity<String> pingURL() {
        return new ResponseEntity<>("ping", HttpStatus.OK);
    }

}
