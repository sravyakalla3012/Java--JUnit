package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class UserRepositoryTest {

    UserRepository repo = new UserRepository();

    // 1️ Valid ID returns non-empty Optional
    @Test
    void testValidUserReturnsOptional() {

        Optional<User> user = repo.findById(1);

        assertTrue(user.isPresent());
    }

    // 2️ Invalid ID returns Optional.empty()
    @Test
    void testInvalidUserReturnsEmpty() {

        Optional<User> user = repo.findById(99);

        assertFalse(user.isPresent());
    }

    // 3️ Calling get() on empty Optional throws exception
    @Test
    void testGetOnEmptyThrowsException() {

        Optional<User> user = repo.findById(99);

        assertThrows(NoSuchElementException.class,
                user::get);
    }

    // 4️ orElse() returns default user when not found
    @Test
    void testOrElseReturnsDefaultUser() {

        User defaultUser = new User(0, "Default");

        User result = repo.findById(99).orElse(defaultUser);

        assertEquals(0, result.getId());
    }

    // 5️ isPresent() works correctly
    @Test
    void testIsPresentWorksCorrectly() {

        assertTrue(repo.findById(1).isPresent());
        assertFalse(repo.findById(100).isPresent());
    }
}
