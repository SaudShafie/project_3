package org.example.project_3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.DTO.IN.CustomerRegisterIN;
import org.example.project_3.Model.Customer;
import org.example.project_3.Model.User;
import org.example.project_3.Service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody CustomerRegisterIN dto) {
        customerService.register(dto);
        return ResponseEntity.ok().body(new ApiResponse("Customer registered successfully"));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok().body(customerService.getAll());
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<?> getById(@RequestParam Integer customerId) {
        return ResponseEntity.ok().body(customerService.getById(customerId));
    }

    @GetMapping("/get-my-profile")
    public ResponseEntity<?> getMyProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(customerService.getMyProfile(user));
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody Customer customer,
                                    @AuthenticationPrincipal User user) {
        customerService.update(user, customer);
        return ResponseEntity.ok().body(new ApiResponse("Customer updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(@RequestParam Integer customerId) {
        customerService.delete(customerId);
        return ResponseEntity.ok().body(new ApiResponse("Customer deleted successfully"));
    }
}
