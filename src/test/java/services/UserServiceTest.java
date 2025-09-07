package services;

import dao.Dao;
import models.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    Dao<User, Long> userDao;
    @InjectMocks
    UserService userService;

    @Test
    void getUserByIdTest_Valid() {
        Long id = 1L;
        User demoUser = getDemoUser();
        when(userDao.findById(id)).thenReturn(Optional.of(demoUser));

        Optional<User> op = userService.getUserById(id);
        assertTrue(op.isPresent());
        assertEquals(op.get(), demoUser);
    }

    @ParameterizedTest
    @MethodSource("getInvalidLongAndNull")
    void getUserByIdTest_Invalid(Long id) {
        when(userDao.findById(id)).thenReturn(Optional.empty());

        Optional<User> op = userService.getUserById(id);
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
    void updateUserTest_Valid() throws NoSuchFieldException, IllegalAccessException {
        Long id = 1L;
        User demoUser = getUserWithSetPrivateField("id", id);
        when(userDao.findById(id)).thenReturn(Optional.of(demoUser));
        userService.updateUser(demoUser);
        verify(userDao).update(demoUser);
    }

    @Test
    void updateUserTest_InvalidLong() throws NoSuchFieldException, IllegalAccessException {
        Long id = 666L;
        when(userDao.findById(id)).thenReturn(Optional.empty());
        User demoUser = getUserWithSetPrivateField("id", id);
        userService.updateUser(demoUser);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void updateUserTest_InvalidNull() throws NoSuchFieldException, IllegalAccessException {
        Long id = null;
        User demoUser = getUserWithSetPrivateField("id", id);
        userService.updateUser(demoUser);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void deleteUserTest_Valid() throws NoSuchFieldException, IllegalAccessException {
        Long id = 1L;
        User demoUser = getUserWithSetPrivateField("id", id);
        when(userDao.findById(id)).thenReturn(Optional.of(demoUser));
        userService.deleteUser(demoUser);
        verify(userDao).delete(demoUser);
    }

    @Test
    void deleteUserTest_InvalidLong() throws NoSuchFieldException, IllegalAccessException {
        Long id = 666L;
        when(userDao.findById(id)).thenReturn(Optional.empty());
        User demoUser = getUserWithSetPrivateField("id", id);
        userService.deleteUser(demoUser);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void deleteUserTest_InvalidNull() throws NoSuchFieldException, IllegalAccessException {
        Long id = null;
        User demoUser = getUserWithSetPrivateField("id", id);
        userService.deleteUser(demoUser);
        verifyNoMoreInteractions(userDao);
    }

    @Test
    void getAllUsersTest_ThereAreUsers() throws NoSuchFieldException, IllegalAccessException {
        List<User> demoUsers = new ArrayList<>();
        for (int i = 0; i < 3; i++)
            demoUsers.add(getUserWithSetPrivateField("id", (long) i));

        when(userDao.findAll()).thenReturn(demoUsers);
        List<User> users = userService.getAllUsers();

        assertEquals(demoUsers.size(), users.size());
        verify(userDao).findAll();
    }

    @Test
    void getAllUsersTest_NoUsers() throws NoSuchFieldException, IllegalAccessException {
        List<User> demoUsers = new ArrayList<>();
        when(userDao.findAll()).thenReturn(demoUsers);

        assertEquals(demoUsers, userService.getAllUsers());
        verify(userDao).findAll();
    }


    private User getDemoUser() {
        return new User("DemoUser", 666, "xxx@yy.zz");
    }

    private static Stream<Long> getInvalidLongAndNull() {
        return Stream.of(666L, null);
    }

    private User getUserWithSetPrivateField(String field, Long id) throws NoSuchFieldException, IllegalAccessException {
        User user = getDemoUser();
        Field f = user.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(user, id);
        f.setAccessible(false);
        return user;
    }
}