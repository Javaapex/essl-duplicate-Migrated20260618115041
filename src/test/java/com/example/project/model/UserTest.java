package com.example.project.model;

import com.example.project.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Period;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private User user;

    @InjectMocks
    private User userInstance;

    @BeforeEach
    void setup() {
        userInstance = new User();
    }

    @Test
    void testGetAge_NullDob_ReturnsNull() {
        userInstance.setDob(null);
        assertEquals(null, userInstance.getAge());
    }

    @Test
    void testGetAge_DobInPast_ReturnsAge() {
        LocalDate dob = LocalDate.of(1990, 1, 1);
        userInstance.setDob(dob);
        assertEquals(33, userInstance.getAge());
    }

    @Test
    void testGetAge_DobToday_ReturnsAge() {
        LocalDate dob = LocalDate.now();
        userInstance.setDob(dob);
        assertEquals(0, userInstance.getAge());
    }

    @Test
    void testGetAge_DobFuture_ReturnsAge() {
        LocalDate dob = LocalDate.now().plusYears(1);
        userInstance.setDob(dob);
        assertEquals(-1, userInstance.getAge());
    }

    @Test
    void testGetAge_NullDob_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, userInstance::getAge);
    }
}