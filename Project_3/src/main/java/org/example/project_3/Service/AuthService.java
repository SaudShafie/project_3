package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.DTO.IN.CustomerRegisterIN;
import org.example.project_3.DTO.IN.EmployeeRegisterIN;
import org.example.project_3.Model.Customer;
import org.example.project_3.Model.Employee;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AuthRepository;
import org.example.project_3.Repository.CustomerRepository;
import org.example.project_3.Repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerCustomer(CustomerRegisterIN dto) {
        validateUniqueCredentials(dto.getUsername(), dto.getEmail());

        User user = buildUser(dto.getUsername(), dto.getPassword(), dto.getName(), dto.getEmail(), "CUSTOMER");

        Customer customer = new Customer();
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setUser(user);
        user.setCustomer(customer);

        customerRepository.save(customer);
    }

    public void registerEmployee(EmployeeRegisterIN dto) {
        validateUniqueCredentials(dto.getUsername(), dto.getEmail());

        User user = buildUser(dto.getUsername(), dto.getPassword(), dto.getName(), dto.getEmail(), "EMPLOYEE");

        Employee employee = new Employee();
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());
        employee.setUser(user);
        user.setEmployee(employee);

        employeeRepository.save(employee);
    }

    public User getById(Integer id) {
        User user = authRepository.findUsersById(id);
        if (user == null) {
            throw new ApiException("User not found");
        }
        return user;
    }

    public void update(Integer id, User updatedUser) {
        User user = getById(id);
        if (updatedUser.getUsername() != null && !updatedUser.getUsername().isEmpty()) {
            user.setUsername(updatedUser.getUsername());
        }
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }
        if (updatedUser.getName() != null && !updatedUser.getName().isEmpty()) {
            user.setName(updatedUser.getName());
        }
        if (updatedUser.getEmail() != null && !updatedUser.getEmail().isEmpty()) {
            user.setEmail(updatedUser.getEmail());
        }
        authRepository.save(user);
    }

    public void delete(Integer id) {
        User user = getById(id);
        authRepository.delete(user);
    }

    private void validateUniqueCredentials(String username, String email) {
        if (authRepository.findUsersByUsername(username) != null) {
            throw new ApiException("Username already exists");
        }
        if (authRepository.findUsersByEmail(email) != null) {
            throw new ApiException("Email already exists");
        }
    }

    private User buildUser(String username, String password, String name, String email, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setName(name);
        user.setEmail(email);
        user.setRole(role);
        return user;
    }
}
