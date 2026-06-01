package com.example.demo.jws_session15_bai5.auth.controller;

import com.example.demo.jws_session15_bai5.auth.dto.AuthRequest;
import com.example.demo.jws_session15_bai5.auth.dto.AuthResponse;
import com.example.demo.jws_session15_bai5.auth.exception.InvalidAuthRequestException;
import com.example.demo.jws_session15_bai5.auth.exception.UsernameAlreadyExistsException;
import com.example.demo.jws_session15_bai5.auth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<AuthResponse> handleUsernameAlreadyExists(UsernameAlreadyExistsException exception) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(AuthResponse.failure(exception.getMessage()));
    }

    @ExceptionHandler({BadCredentialsException.class, UsernameNotFoundException.class})
    public ResponseEntity<AuthResponse> handleBadCredentials() {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(AuthResponse.failure("Invalid username or password"));
    }

    @ExceptionHandler(InvalidAuthRequestException.class)
    public ResponseEntity<AuthResponse> handleInvalidAuthRequest(InvalidAuthRequestException exception) {
        return ResponseEntity
                .badRequest()
                .body(AuthResponse.failure(exception.getMessage()));
    }
}
