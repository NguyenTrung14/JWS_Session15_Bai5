package com.example.demo.jws_session15_bai5.auth.repository;

import com.example.demo.jws_session15_bai5.auth.model.UserAccount;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class UserAccountRepository {

    private final ConcurrentMap<String, UserAccount> users = new ConcurrentHashMap<>();

    public boolean existsByUsername(String username) {
        return users.containsKey(normalize(username));
    }

    public Optional<UserAccount> findByUsername(String username) {
        return Optional.ofNullable(users.get(normalize(username)));
    }

    public boolean saveIfAbsent(UserAccount userAccount) {
        String username = normalize(userAccount.username());
        UserAccount normalizedUser = new UserAccount(username, userAccount.encodedPassword());
        return users.putIfAbsent(username, normalizedUser) == null;
    }

    private String normalize(String username) {
        return username == null ? "" : username.trim();
    }
}
