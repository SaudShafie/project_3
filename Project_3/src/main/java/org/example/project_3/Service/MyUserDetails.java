package org.example.project_3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project_3.Api.ApiException;
import org.example.project_3.Model.User;
import org.example.project_3.Repository.AuthRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetails implements UserDetailsService {
    private final AuthRepository authRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = authRepository.findUsersByUsername(username);
        if (user == null) {
            throw new ApiException("wrong username or password");
        }
        return user;
    }
}
