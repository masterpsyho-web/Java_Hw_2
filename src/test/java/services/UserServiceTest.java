package services;

import dao.Dao;
import models.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    Dao<User, Long> userDao;
    @InjectMocks
    UserService userService;

    @Test
    void getUserById_Valid() {
        Long id = 1L;
        User demoUser = getDemoUser();
        when(userDao.findById(id)).thenReturn(Optional.of(demoUser));

        Optional<User> op = userService.getUserById(id);
        assertTrue(op.isPresent());
        assertEquals(op.get(), demoUser);
    }

    @Test
    void getUserById_Invalid() {
        Long id = 666L;
        when(userDao.findById(id)).thenReturn(Optional.empty());

        Optional<User> op = userService.getUserById(id);
        assertFalse(op.isPresent());
    }

    @Test
    void getUserById_Null() {
        when(userDao.findById(null)).thenReturn(Optional.empty());

        Optional<User> op = userService.getUserById(null);
        assertFalse(op.isPresent());
    }

    @Test
    void saveUserTest_Valid() {
        User demoUser = getDemoUser();
        userService.saveUser(demoUser);
        verify(userDao).save(demoUser);
    }

    @Test
    void saveUserTest_Null() {
        userService.saveUser(null);
        verifyNoMoreInteractions(userDao);
    }



    @Test
    void updateUserTest_Null() {
        userService.updateUser(null);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void deleteUserTest_Valid() {

    }

    @Test
    void getAllUsers() {
    }

    private User getDemoUser() {
        return new User("DemoUser", 666, "xxx@yy.zz");
    }
}