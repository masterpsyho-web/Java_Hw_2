package services;

import dao.Dao;
import dao.UserDao;
import models.User;

import java.util.List;
import java.util.Optional;

public class UserService {
    private final Dao<User, Long> userDao;

    public UserService() {
        this.userDao = new UserDao();
    }

    public UserService(Dao<User, Long> userDao) {
        this.userDao = userDao;
    }

    public Optional<User> getUserById(Long id) {
        if (id == null || id <= 0) {
            System.out.println("Данный Id не существует");
        }
        return userDao.findById(id);
    }

    public void saveUser(User user) {
        if (user != null) {
            userDao.save(user);
        } else  {
            System.out.println("Объект неизвестен");
            throw new RuntimeException();
        }
    }

    public void updateUser(User user) {
        if (user != null && userIsExist(user.getId())) {
            userDao.update(user);
        } else {
            System.out.println("Объект неизвестен либо не найден объект с таким Id");
        }
    }

    public void deleteUser(User user) {
        if (user != null && userIsExist(user.getId())) {
            userDao.delete(user);
        } else {
            System.out.println("Объект неизвестен либо не найден объект с таким Id");
        }
    }

    public List<User> getAllUsers() {
        List<User> users = userDao.findAll();
        if (users.isEmpty()) {
            System.out.println("Объекты не найдены");
        }
        return users;
    }

    private boolean userIsExist(Long id) {
        return id != null && userDao.findById(id).isPresent();
    }

}
