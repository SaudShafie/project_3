package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.DTO.IN.CustomerRegisterIN;
import org.example.project_3.Model.Customer;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AuthRepository;
import org.example.project_3.Repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(CustomerRegisterIN dto) {
        if (authRepository.findUsersByUsername(dto.getUsername()) != null) {
            throw new ApiException("Username already exists");
        }
        if (authRepository.findUsersByEmail(dto.getEmail()) != null) {
            throw new ApiException("Email already exists");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole("CUSTOMER");

        Customer customer = new Customer();
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setUser(user);
        user.setCustomer(customer);

        customerRepository.save(customer);
    }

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

    public Customer getMyProfile(User user) {
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return customer;
    }

    public void update(User currentUser, Customer updatedCustomer) {
        Customer customer;
        if ("CUSTOMER".equals(currentUser.getRole())) {
            customer = getMyProfile(currentUser);
        } else {
            if (updatedCustomer.getId() == null) {
                throw new ApiException("Customer id is required");
            }
            customer = getById(updatedCustomer.getId());
            verifyAccess(customer, currentUser);
        }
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
