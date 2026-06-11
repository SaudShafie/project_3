package org.example.project_3.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiResponse;
import org.example.project_3.Model.User;
import org.example.project_3.Service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    @GetMapping("/get-by-id")
    public ResponseEntity<?> getById(@RequestParam Integer userId) {
        return ResponseEntity.ok().body(authService.getById(userId));
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestParam Integer userId, @RequestBody User user) {
        authService.update(userId, user);
        return ResponseEntity.ok().body(new ApiResponse("User updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(@RequestParam Integer userId) {
        authService.delete(userId);
        return ResponseEntity.ok().body(new ApiResponse("User deleted successfully"));
    }
}
