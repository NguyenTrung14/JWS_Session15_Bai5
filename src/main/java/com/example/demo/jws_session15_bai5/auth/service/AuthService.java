package com.example.demo.jws_session15_bai5.auth.service;

import com.example.demo.jws_session15_bai5.auth.dto.AuthRequest;
import com.example.demo.jws_session15_bai5.auth.dto.AuthResponse;
import com.example.demo.jws_session15_bai5.auth.exception.InvalidAuthRequestException;
import com.example.demo.jws_session15_bai5.auth.exception.UsernameAlreadyExistsException;
import com.example.demo.jws_session15_bai5.auth.model.UserAccount;
import com.example.demo.jws_session15_bai5.auth.repository.UserAccountRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class AuthService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserAccountRepository userAccountRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager
    ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse register(AuthRequest request) {
        String username = requireUsername(request);
        String password = requirePassword(request);

        if (userAccountRepository.existsByUsername(username)) {
            throw new UsernameAlreadyExistsException(username);
        }

        String encodedPassword = passwordEncoder.encode(password);
        boolean created = userAccountRepository.saveIfAbsent(new UserAccount(username, encodedPassword));

        if (!created) {
            throw new UsernameAlreadyExistsException(username);
        }

        return AuthResponse.success("Registration successful", username);
    }

    public AuthResponse login(AuthRequest request) {
        String username = requireUsername(request);
        String password = requirePassword(request);

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        return AuthResponse.success("Login successful", authentication.getName());
    }

    private String requireUsername(AuthRequest request) {
        String username = request == null ? null : request.username();

        if (!StringUtils.hasText(username)) {
            throw new InvalidAuthRequestException("Username is required");
        }

        return username.trim();
    }

    private String requirePassword(AuthRequest request) {
        String password = request == null ? null : request.password();

        if (!StringUtils.hasText(password)) {
            throw new InvalidAuthRequestException("Password is required");
        }

        return password;
    }
}
