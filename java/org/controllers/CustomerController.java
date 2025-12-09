package org.controllers;

import org.dtos.request.BookingArtisanRequest;
import org.dtos.request.CustomerLoginRequest;
import org.dtos.request.RegisterCustomerRequest;
import org.dtos.response.APIResponse;
import org.exceptions.TradeBridgeAppException;
import org.services.CustomerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerServices customerService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterCustomerRequest request) {
        try {
            return new ResponseEntity<>(new APIResponse(true, customerService.registerCustomer(request)), HttpStatus.CREATED);
        }
        catch(TradeBridgeAppException ex) {
            return new ResponseEntity<>(new APIResponse(false, ex.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody CustomerLoginRequest request) {
        try {
            return new ResponseEntity<>(new APIResponse(true, customerService.loginCustomer(request)), HttpStatus.OK);
        } catch(TradeBridgeAppException ex) {
            return new ResponseEntity<>(new APIResponse(false, ex.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/book-artisan")
    public ResponseEntity<?> bookArtisan(@RequestBody BookingArtisanRequest request) {
        try {
            return new ResponseEntity<>(new APIResponse(true, customerService.bookArtisan(request)), HttpStatus.OK);
        } catch(TradeBridgeAppException ex) {
            return new ResponseEntity<>(new APIResponse(false, ex.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
