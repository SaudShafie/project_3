package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.DTO.IN.EmployeeRegisterIN;
import org.example.project_3.Model.Employee;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AuthRepository;
import org.example.project_3.Repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(EmployeeRegisterIN dto) {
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
        user.setRole("EMPLOYEE");

        Employee employee = new Employee();
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());
        employee.setUser(user);
        user.setEmployee(employee);

        employeeRepository.save(employee);
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(Integer id) {
        Employee employee = employeeRepository.findEmployeeById(id);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        return employee;
    }

    public Employee getMyProfile(User user) {
        Employee employee = employeeRepository.findEmployeeByUser(user);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        return employee;
    }

    public void update(User currentUser, Employee updatedEmployee) {
        Employee employee;
        if ("EMPLOYEE".equals(currentUser.getRole())) {
            employee = getMyProfile(currentUser);
        } else {
            if (updatedEmployee.getId() == null) {
                throw new ApiException("Employee id is required");
            }
            employee = getById(updatedEmployee.getId());
            verifyAccess(employee, currentUser);
        }
        if (updatedEmployee.getPosition() != null && !updatedEmployee.getPosition().isEmpty()) {
            employee.setPosition(updatedEmployee.getPosition());
        }
        if (updatedEmployee.getSalary() != null) {
            employee.setSalary(updatedEmployee.getSalary());
        }
        employeeRepository.save(employee);
    }

    public void delete(Integer id) {
        Employee employee = getById(id);
        employeeRepository.delete(employee);
    }

    private void verifyAccess(Employee employee, User currentUser) {
        if ("EMPLOYEE".equals(currentUser.getRole())
                && !employee.getUser().getId().equals(currentUser.getId())) {
            throw new ApiException("You are not allowed to modify this employee");
        }
    }
}
