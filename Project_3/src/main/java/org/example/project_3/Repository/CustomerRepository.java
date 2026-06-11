package org.example.project_3.Repository;

import org.example.project_3.Model.Customer;
import org.example.project_3.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    Customer findCustomerById(Integer id);

    Customer findCustomerByUser(User user);

    Customer findCustomerByUserId(Integer userId);
}
