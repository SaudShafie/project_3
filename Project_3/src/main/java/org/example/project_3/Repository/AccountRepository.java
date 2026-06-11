package org.example.project_3.Repository;

import org.example.project_3.Model.Account;
import org.example.project_3.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {

    Account findAccountById(Integer id);

    Account findAccountByAccountNumber(String accountNumber);

    List<Account> findAccountsByCustomer(Customer customer);

    List<Account> findAccountsByCustomerId(Integer customerId);
}
