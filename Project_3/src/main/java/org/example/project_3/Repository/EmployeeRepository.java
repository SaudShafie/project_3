package org.example.project_3.Repository;

import org.example.project_3.Model.Employee;
import org.example.project_3.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Employee findEmployeeById(Integer id);

    Employee findEmployeeByUser(User user);

    Employee findEmployeeByUserId(Integer userId);
}
