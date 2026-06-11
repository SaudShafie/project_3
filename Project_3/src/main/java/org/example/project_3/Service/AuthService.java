package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AuthRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    public User getById(Integer id) {
        User user = authRepository.findUsersById(id);
        if (user == null) {
            throw new ApiException("User not found");
        }
        return user;
    }

    public void update(Integer id, User updatedUser) {
        User user = getById(id);
        if (updatedUser.getUsername() != null && !updatedUser.getUsername().isEmpty()) {
            user.setUsername(updatedUser.getUsername());
        }
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }
        if (updatedUser.getName() != null && !updatedUser.getName().isEmpty()) {
            user.setName(updatedUser.getName());
        }
        if (updatedUser.getEmail() != null && !updatedUser.getEmail().isEmpty()) {
            user.setEmail(updatedUser.getEmail());
        }
        authRepository.save(user);
    }

    public void delete(Integer id) {
        User user = getById(id);
        authRepository.delete(user);
    }
}
