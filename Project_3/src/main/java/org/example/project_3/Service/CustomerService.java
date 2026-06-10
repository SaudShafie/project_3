package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.Model.Customer;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    public Customer getById(Integer id) {
        Customer customer = customerRepository.findCustomerById(id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return customer;
    }

    public Customer getByUserId(Integer userId) {
        Customer customer = customerRepository.findCustomerByUserId(userId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return customer;
    }

    public void update(Integer id, Customer updatedCustomer, User currentUser) {
        Customer customer = getById(id);
        verifyAccess(customer, currentUser);
        if (updatedCustomer.getPhoneNumber() != null && !updatedCustomer.getPhoneNumber().isEmpty()) {
            customer.setPhoneNumber(updatedCustomer.getPhoneNumber());
        }
        customerRepository.save(customer);
    }

    public void delete(Integer id) {
        Customer customer = getById(id);
        customerRepository.delete(customer);
    }

    private void verifyAccess(Customer customer, User currentUser) {
        if ("CUSTOMER".equals(currentUser.getRole())
                && !customer.getUser().getId().equals(currentUser.getId())) {
            throw new ApiException("You are not allowed to modify this customer");
        }
    }
}
