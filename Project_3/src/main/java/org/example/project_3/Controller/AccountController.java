package org.example.project_3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.DTO.IN.AmountIN;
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

    @PutMapping("/activate/{id}")
    public ResponseEntity<?> activate(@PathVariable Integer id) {
        return ResponseEntity.ok().body(accountService.activate(id));
    }

    @PutMapping("/block/{id}")
    public ResponseEntity<?> block(@PathVariable Integer id) {
        return ResponseEntity.ok().body(accountService.block(id));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(accountService.getById(id));
    }

    @GetMapping("/get-my-accounts")
    public ResponseEntity<?> getMyAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.getMyAccounts(user));
    }

    @GetMapping("/get-by-customer/{customerId}")
    public ResponseEntity<?> getByCustomer(@PathVariable Integer customerId) {
        return ResponseEntity.ok().body(accountService.getByCustomerId(customerId));
    }

    @PostMapping("/deposit/{id}")
    public ResponseEntity<?> deposit(@PathVariable Integer id,
                                     @Valid @RequestBody AmountIN dto,
                                     @AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.deposit(id, dto, user));
    }

    @PostMapping("/withdraw/{id}")
    public ResponseEntity<?> withdraw(@PathVariable Integer id,
                                      @Valid @RequestBody AmountIN dto,
                                      @AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(accountService.withdraw(id, dto, user));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@Valid @RequestBody TransferIN dto,
                                      @AuthenticationPrincipal User user) {
        accountService.transfer(dto, user);
        return ResponseEntity.ok().body(new ApiResponse("Transfer completed successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        accountService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Account deleted successfully"));
    }
}
