package com.SpringBootProject.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.SpringBootProject.service.CustomerService;
import com.SpringBootProject.entity.Customer;
import com.SpringBootProject.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{

	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Customer createCustomer(Customer customer) {
		
		return customerRepository.save(customer);
		//save all the data of the customer 
		//in the database 
	}
	
	@Override
	public List<Customer> getAllDetailsOfTheCustomer() {
		
		return customerRepository.findAll();
	}
	

	@Override
	public Optional<Customer> getDetailsOfTheCustomerById(int id) {
		
		return customerRepository.findById(id);
	}

	@Override
	public Customer updateDetailsOfTheCustomer(int id, Customer customer) {
		
		Customer customer1=customerRepository.findById(id).orElse(null);
		if(customer1!=null)
		{
			return customerRepository.save(customer);
			//updated data stored in the database
		}
		else 
		{
			return null;
		}
	}
	
	@Override
	public void deleteDetailsOfTheCustomerById(int id) {
		
		 customerRepository.deleteById(id);
	}
	
	@Override
	public void deleteAllDetailsOfTheCustomer() {
		
		customerRepository.deleteAll();
	}
}

