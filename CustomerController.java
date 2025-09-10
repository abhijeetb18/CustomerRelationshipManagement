package com.SpringBootProject.controller;

import com.SpringBootProject.service.CustomerService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.SpringBootProject.entity.Customer;
import com.SpringBootProject.service.CustomerService;

@RestController
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/createCustomer")
	public Customer createCustomer(@RequestBody Customer customer)
	{
		return customerService.createCustomer(customer);
	}
	
	@GetMapping("/selectCustomer")
	public List<Customer> getAllDetailsOfTheCustomer()
	{
		return customerService.getAllDetailsOfTheCustomer();
	}
	
	@GetMapping("/selectCustomer/{id}")
	public Optional<Customer> getDetailsOfTheCustomerById(@PathVariable int id)
	{
		return customerService.getDetailsOfTheCustomerById(id);
	}
	
	@PutMapping("/updateCustomer/{id}")
	public Customer updateDetailsOfTheCustomer(@PathVariable int id,@RequestBody Customer customer)
	{
		return customerService.updateDetailsOfTheCustomer(id, customer);
	}
	
	@DeleteMapping("/deleteCustomer/{id}")
	public void deleteDetailsOfTheCustomerById(@PathVariable int id)
	{
		customerService.deleteDetailsOfTheCustomerById(id);
	}
	
	@DeleteMapping("/deleteCustomer")
	public void deleteAllDetailsOfTheCustomer()
	{
		customerService.deleteAllDetailsOfTheCustomer();
	}	
}
