package org.example.project_3.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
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

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok().body(employeeService.getAll());
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(employeeService.getById(id));
    }

    @GetMapping("/get-my-profile")
    public ResponseEntity<?> getMyProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok().body(employeeService.getByUserId(user.getId()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id,
                                    @RequestBody Employee employee,
                                    @AuthenticationPrincipal User user) {
        employeeService.update(id, employee, user);
        return ResponseEntity.ok().body(new ApiResponse("Employee updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        employeeService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("Employee deleted successfully"));
    }
}
