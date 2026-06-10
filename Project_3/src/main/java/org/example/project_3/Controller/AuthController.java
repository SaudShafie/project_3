package org.example.project_3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.DTO.IN.CustomerRegisterIN;
import org.example.project_3.DTO.IN.EmployeeRegisterIN;
import org.example.project_3.Service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/customer")
    public ResponseEntity<?> registerCustomer(@Valid @RequestBody CustomerRegisterIN dto) {
        authService.registerCustomer(dto);
        return ResponseEntity.ok().body(new ApiResponse("Customer registered successfully"));
    }

    @PostMapping("/register/employee")
    public ResponseEntity<?> registerEmployee(@Valid @RequestBody EmployeeRegisterIN dto) {
        authService.registerEmployee(dto);
        return ResponseEntity.ok().body(new ApiResponse("Employee registered successfully"));
    }
}
