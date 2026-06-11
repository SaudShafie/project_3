package org.example.project_3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.DTO.IN.EmployeeRegisterIN;
import org.example.project_3.Model.Employee;
import org.example.project_3.Model.User;
import org.example.project_3.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody EmployeeRegisterIN dto) {
        employeeService.register(dto);
        return ResponseEntity.ok().body(new ApiResponse("Employee registered successfully"));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok().body(employeeService.getAll());
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<?> getById(@RequestParam Integer employeeId) {
        return ResponseEntity.ok().body(employeeService.getById(employeeId));
    }

    @GetMapping("/get-my-profile")
    public ResponseEntity<?> getMyProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(employeeService.getMyProfile(user));
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody Employee employee,
                                    @AuthenticationPrincipal User user) {
        employeeService.update(user, employee);
        return ResponseEntity.ok().body(new ApiResponse("Employee updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(@RequestParam Integer employeeId) {
        employeeService.delete(employeeId);
        return ResponseEntity.ok().body(new ApiResponse("Employee deleted successfully"));
    }
}
