package com.hotelmanagement;

import com.hotelmanagement.service.AuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    private final AuthService authService =
            new AuthService();

    @Test
    void loginTest() {

        boolean result =
                authService.login(
                        "admin",
                        "1234"
                );

        assertTrue(result);

        System.out.println(
                "Authentication Test Passed"
        );
    }
}