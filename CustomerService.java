package com.SpringBootProject.service;

import com.SpringBootProject.service.CustomerService;
import java.util.List;
import java.util.Optional;
import com.SpringBootProject.entity.Customer;

public interface CustomerService {

	public Customer createCustomer(Customer customer);
	
	public List<Customer> getAllDetailsOfTheCustomer();
	
	public Optional<Customer> getDetailsOfTheCustomerById(int id);
	
	public Customer updateDetailsOfTheCustomer(int id,Customer customer);
	
	public void deleteDetailsOfTheCustomerById(int id);
	
	public void deleteAllDetailsOfTheCustomer();
}
