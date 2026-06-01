package com.example.demo.jws_session15_bai5.auth.service;

import com.example.demo.jws_session15_bai5.auth.model.UserAccount;
import com.example.demo.jws_session15_bai5.auth.repository.UserAccountRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class QuickPayUserDetailsService implements UserDetailsService {

    private final UserAccountRepository userAccountRepository;

    public QuickPayUserDetailsService(UserAccountRepository userAccountRepository) {
        this.userAccountRepository = userAccountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccount userAccount = userAccountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return User.withUsername(userAccount.username())
                .password(userAccount.encodedPassword())
                .roles("USER")
                .build();
    }
}
