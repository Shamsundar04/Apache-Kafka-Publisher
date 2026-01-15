package com.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.backend.model.Customer;
import com.backend.util.KafkaConstants;

@Service
public class CustomerService {
	
	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	public String sendCustomerData(List<Customer> customers) {
		for (Customer customer : customers) {
			kafkaTemplate.send(KafkaConstants.TOPIC,customer);
			System.out.println("message data added");
		}
		return "Customer List Sent Successfully";
	}
}