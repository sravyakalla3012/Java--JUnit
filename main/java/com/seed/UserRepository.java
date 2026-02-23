package com.seed;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private List<User> users = Arrays.asList(
            new User(1, "Alice"),
            new User(2, "Bob")
    );

    public Optional<User> findById(int id) {

        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }
}