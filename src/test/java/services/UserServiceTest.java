package services;

import dao.Dao;
import models.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    Dao<User, Long> userDao;
    @InjectMocks
    UserService userService;

    @Test
    void getUserById() {
    }

    @Test
    void saveUserValidTest() {
        User demoUser = getDemoUser();
        userService.saveUser(demoUser);
        verify(userDao).save(demoUser);
    }

    @Test
    void saveUserNullTest() {
        userService.saveUser(null);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void updateUserTest() {

    }

    @Test
    void deleteUser() {
    }

    @Test
    void getAllUsers() {
    }

    private User getDemoUser() {
        return new User("DemoUser", 666, "xxx@yy.zz");
    }
}