package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BankAccountTest {

    @Test
    void testInitialBalance() {
        BankAccount account = new BankAccount(1000);
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testDepositValidAmount() {
        BankAccount account = new BankAccount(500);
        account.deposit(200);
        assertEquals(700, account.getBalance());
    }

    @Test
    void testDepositNegativeAmount() {
        BankAccount account = new BankAccount(500);
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-100);
        });
    }

    @Test
    void testWithdrawValidAmount() {
        BankAccount account = new BankAccount(800);
        account.withdraw(300);
        assertEquals(500, account.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        BankAccount account = new BankAccount(400);
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(500);
        });
    }
}
