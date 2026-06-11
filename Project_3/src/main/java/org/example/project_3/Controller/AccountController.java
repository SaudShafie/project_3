package org.example.project_3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.DTO.IN.AccountAmountIN;
import org.example.project_3.DTO.IN.AccountNumberIN;
import org.example.project_3.DTO.IN.CreateAccountIN;
import org.example.project_3.DTO.IN.TransferIN;
import org.example.project_3.Model.User;
import org.example.project_3.Service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody CreateAccountIN dto) {
        return ResponseEntity.ok().body(accountService.createAccount(dto));
    }

    @PutMapping("/activate")
    public ResponseEntity<?> activate(@Valid @RequestBody AccountNumberIN dto) {
        return ResponseEntity.ok().body(accountService.activate(dto.getAccountNumber()));
    }

    @PutMapping("/block")
    public ResponseEntity<?> block(@Valid @RequestBody AccountNumberIN dto) {
        return ResponseEntity.ok().body(accountService.block(dto.getAccountNumber()));
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<?> getByAccountNumber(@RequestParam String accountNumber,
                                                @AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.getByAccountNumber(accountNumber, user));
    }

    @GetMapping("/get-my-accounts")
    public ResponseEntity<?> getMyAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.getMyAccounts(user));
    }

    @GetMapping("/get-by-customer")
    public ResponseEntity<?> getByCustomer(@RequestParam Integer customerId) {
        return ResponseEntity.ok().body(accountService.getByCustomerId(customerId));
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@Valid @RequestBody AccountAmountIN dto,
                                     @AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.deposit(dto, user));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@Valid @RequestBody AccountAmountIN dto,
                                      @AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.withdraw(dto, user));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@Valid @RequestBody TransferIN dto,
                                      @AuthenticationPrincipal User user) {
        accountService.transfer(dto, user);
        return ResponseEntity.ok().body(new ApiResponse("Transfer completed successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(@RequestParam String accountNumber) {
        accountService.delete(accountNumber);
        return ResponseEntity.ok().body(new ApiResponse("Account deleted successfully"));
    }
}
