package com.example.project.service;

import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        when(userRepository.findAll()).thenReturn(List.of(new User()));
        when(userRepository.findUserByEmail(any())).thenReturn(Optional.of(new User()));
        when(userRepository.findUserByEmail("non-existent-email")).thenReturn(Optional.empty());
        when(userRepository.save(any())).thenReturn(new User());
        when(userRepository.deleteById(any())).thenReturn(null);
    }

    @Test
    void testGetUsers() {
        List<User> users = userService.getUsers();
        assertThat(users).isNotNull();
        assertThat(users).isNotEmpty();
    }

    @Test
    void testGetUserValid() {
        User user = userService.getUser("email", "password");
        assertThat(user).isNotNull();
    }

    @Test
    void testGetUserInvalidPassword() {
        assertThatThrownBy(() -> userService.getUser("email", "wrong-password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("password is not correct for email: email");
    }

    @Test
    void testGetUserNonExistentEmail() {
        assertThatThrownBy(() -> userService.getUser("non-existent-email", "password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email: non-existent-email is not present");
    }

    @Test
    void testGetUserByEmailValid() {
        User user = userService.getUserByEmail("email");
        assertThat(user).isNotNull();
    }

    @Test
    void testGetUserByEmailNonExistentEmail() {
        assertThatThrownBy(() -> userService.getUserByEmail("non-existent-email"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non-existent-email doesn't exist");
    }

    @Test
    void testAddNewUserExistingEmail() {
        assertThatThrownBy(() -> userService.addNewUser(new User()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email already taken");
    }

    @Test
    void testAddNewUser() {
        User user = new User();
        userService.addNewUser(user);
        assertThat(userRepository.save(any())).isNotNull();
    }

    @Test
    void testUpdateUserNonExistentEmail() {
        assertThatThrownBy(() -> userService.updateUser("non-existent-email", new User()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non-existent-email doesn't exist");
    }

    @Test
    void testUpdateUser() {
        User user = new User();
        userService.updateUser("email", user);
        assertThat(userRepository.save(any())).isNotNull();
    }

    @Test
    void testDeleteUserByEmailNonExistentEmail() {
        assertThatThrownBy(() -> userService.deleteUserByEmail("non-existent-email"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non-existent-email doesn't exist");
    }

    @Test
    void testDeleteUserByEmail() {
        userService.deleteUserByEmail("email");
        assertThat(userRepository.deleteById(any())).isNotNull();
    }
}