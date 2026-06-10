package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.DTO.IN.AmountIN;
import org.example.project_3.DTO.IN.CreateAccountIN;
import org.example.project_3.DTO.IN.TransferIN;
import org.example.project_3.Model.Account;
import org.example.project_3.Model.Customer;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AccountRepository;
import org.example.project_3.Repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final Random random = new Random();

    public Account createAccount(CreateAccountIN dto) {
        Customer customer = customerRepository.findCustomerById(dto.getCustomerId());
        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        Account account = new Account();
        account.setAccountNumber(generateUniqueAccountNumber());
        account.setBalance(BigDecimal.ZERO);
        account.setActive(false);
        account.setCustomer(customer);
        return accountRepository.save(account);
    }

    public Account activate(Integer id) {
        Account account = getById(id);
        account.setActive(true);
        return accountRepository.save(account);
    }

    public Account block(Integer id) {
        Account account = getById(id);
        account.setActive(false);
        return accountRepository.save(account);
    }

    public Account getById(Integer id) {
        Account account = accountRepository.findAccountById(id);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        return account;
    }

    public List<Account> getByCustomerId(Integer customerId) {
        return accountRepository.findAccountsByCustomerId(customerId);
    }

    public List<Account> getMyAccounts(User user) {
        Customer customer = customerRepository.findCustomerByUserId(user.getId());
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return accountRepository.findAccountsByCustomer(customer);
    }

    @Transactional
    public Account deposit(Integer id, AmountIN dto, User user) {
        Account account = getById(id);
        verifyAccountAccess(account, user);
        ensureActive(account);
        account.setBalance(account.getBalance().add(dto.getAmount()));
        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(Integer id, AmountIN dto, User user) {
        Account account = getById(id);
        verifyAccountAccess(account, user);
        ensureActive(account);
        if (account.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new ApiException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(dto.getAmount()));
        return accountRepository.save(account);
    }

    @Transactional
    public void transfer(TransferIN dto, User user) {
        Account fromAccount = getById(dto.getFromAccountId());
        verifyAccountAccess(fromAccount, user);
        ensureActive(fromAccount);

        Account toAccount = accountRepository.findAccountByAccountNumber(dto.getToAccountNumber());
        if (toAccount == null) {
            throw new ApiException("Destination account not found");
        }
        ensureActive(toAccount);

        if (fromAccount.getId().equals(toAccount.getId())) {
            throw new ApiException("Cannot transfer to the same account");
        }
        if (fromAccount.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new ApiException("Insufficient balance");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(dto.getAmount()));
        toAccount.setBalance(toAccount.getBalance().add(dto.getAmount()));
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }

    public void delete(Integer id) {
        Account account = getById(id);
        accountRepository.delete(account);
    }

    private void verifyAccountAccess(Account account, User user) {
        if ("CUSTOMER".equals(user.getRole())) {
            Customer customer = customerRepository.findCustomerByUserId(user.getId());
            if (customer == null || !account.getCustomer().getId().equals(customer.getId())) {
                throw new ApiException("You are not allowed to access this account");
            }
        }
    }

    private void ensureActive(Account account) {
        if (!account.isActive()) {
            throw new ApiException("Account is not active");
        }
    }

    private String generateUniqueAccountNumber() {
        String accountNumber;
        do {
            accountNumber = String.format("%04d-%04d-%04d-%04d",
                    random.nextInt(10000),
                    random.nextInt(10000),
                    random.nextInt(10000),
                    random.nextInt(10000));
        } while (accountRepository.findAccountByAccountNumber(accountNumber) != null);
        return accountNumber;
    }
}
