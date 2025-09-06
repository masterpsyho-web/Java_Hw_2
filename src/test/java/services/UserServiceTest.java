package services;

import dao.Dao;
import models.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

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
        User user = new User("DemoUser", 666, "xxx@yy.zz");
        userService.saveUser(user);
        verify(userDao).save(user);
    }

    @Test
    void saveUserNullTest() {
        User user = null;
        userService.saveUser(null);
        verify(userDao).save(user);
    }

    @Test
    void updateUser() {
    }

    @Test
    void deleteUser() {
    }

    @Test
    void getAllUsers() {
    }
}