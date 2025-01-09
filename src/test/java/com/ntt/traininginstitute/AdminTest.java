package com.ntt.traininginstitute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Admin;

public class AdminTest {

    private Admin admin;

    @BeforeEach
    public void setUp() {
        admin = new Admin();
    }

    @Test
    public void testGetSetAdminId() {
        int adminId = 123;
        admin.setAdminId(adminId);
        assertEquals(adminId, admin.getAdminId());
    }

    @Test
    public void testGetSetPassword() {
        String password = "password123";
        admin.setPassword(password);
        assertEquals(password, admin.getPassword());
    }

    @Test
    public void testToString() {
        admin.setAdminId(123);
        admin.setPassword("password123");
        String expectedToString = "Admin [adminId=123, password=password123]";
        assertEquals(expectedToString, admin.toString());
    }
}
