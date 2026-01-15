package com.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.backend.model.Customer;
import com.backend.service.CustomerService;

@RestController
public class CustomerRestConstroller {

	@Autowired
	private CustomerService service;
	
	@PostMapping("/customers")
	public String sendCustomers(@RequestBody List<Customer> customers) {
		return service.sendCustomerData(customers);
	}
}
