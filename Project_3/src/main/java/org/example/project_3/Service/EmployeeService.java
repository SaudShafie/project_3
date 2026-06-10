package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.Model.Employee;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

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

    public Employee getByUserId(Integer userId) {
        Employee employee = employeeRepository.findEmployeeByUserId(userId);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        return employee;
    }

    public void update(Integer id, Employee updatedEmployee, User currentUser) {
        Employee employee = getById(id);
        verifyAccess(employee, currentUser);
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
