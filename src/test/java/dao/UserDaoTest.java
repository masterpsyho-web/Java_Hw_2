package dao;

import models.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(Lifecycle.PER_CLASS)
class UserDaoTest {
    private static final String DEMO_NAME = "Demo User";
    private static final String OTHER_NAME = "Other User";
    private static final String DEMO_EMAIL = "xxx@yy.zz";
    private static final String OTHER_EMAIL = "ppp@oo.ii";
    private static final int DEMO_AGE = 13;
    private static final int OTHER_AGE = 666;

    private SessionFactory sessionFactory;
    private Dao<User, Long> userDao;

    @BeforeAll
    void setup() {
        sessionFactory = TestHibernateSFU.getSessionFactory();
        userDao = new UserDao(sessionFactory);
    }

    @AfterAll
    void tearDown() {
        sessionFactory.close();
        TestHibernateSFU.shutdown();
    }

    @BeforeEach
    void clearDatabase() {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.createNativeQuery("TRUNCATE TABLE users RESTART IDENTITY CASCADE").executeUpdate();
            session.getTransaction().commit();
        }
    }

    @Test
    void saveAndFindByIdTest_Valid() {
        User user = new User(DEMO_NAME, DEMO_AGE, DEMO_EMAIL);

        userDao.save(user);
        Optional<User> opUser = userDao.findById(user.getId());

        assertTrue(opUser.isPresent());
        assertEquals(DEMO_NAME, opUser.get().getName());
        assertEquals(DEMO_EMAIL, opUser.get().getEmail());
        assertEquals(DEMO_AGE, opUser.get().getAge());
        assertTrue(isTimeMatch(user, opUser));
    }

    @Test
    void saveTest_Invalid() {
        Exception e = assertThrows(Exception.class, () -> userDao.save(null));
        assertTrue(e.getMessage().contains(" is closed"));
    }

    @Test
    void findByIdTest_Invalid() {
        assertTrue(userDao.findById(null).isEmpty());
    }

    @Test
    void findAllTest_Valid() {
        for (int i = 0; i < 10; i++)
            userDao.save(new User("Demo_" + i, i, i + "@" + i + ".xx"));

        assertEquals(10, userDao.findAll().size());
    }

    @Test
    void findAllTest_Invalid() {
        assertTrue(userDao.findAll().isEmpty());
    }

    @Test
    void updateTest_Valid() {
        User user = new User(DEMO_NAME, DEMO_AGE, DEMO_EMAIL);

        userDao.save(user);
        user.setEmail(OTHER_EMAIL);
        user.setAge(OTHER_AGE);
        user.setName(OTHER_NAME);

        userDao.update(user);
        Optional<User> opUser = userDao.findById(user.getId());

        assertTrue(opUser.isPresent());
        assertEquals(OTHER_NAME, opUser.get().getName());
        assertEquals(OTHER_EMAIL, opUser.get().getEmail());
        assertEquals(OTHER_AGE, opUser.get().getAge());
        assertTrue(isTimeMatch(user, opUser));
    }

    @Test
    void updateTest_Invalid() {
        Exception e = assertThrows(Exception.class, () -> userDao.update(null));
        assertTrue(e.getMessage().contains(" is closed"));
    }

    @Test
    void deleteTest_Valid() {
        User user = new User(DEMO_NAME, DEMO_AGE, DEMO_EMAIL);
        userDao.save(user);
        userDao.delete(user);
        Optional<User> opUser = userDao.findById(user.getId());

        assertTrue(opUser.isEmpty());
    }

    @Test
    void deleteTest_Invalid() {
        Exception e = assertThrows(Exception.class, () -> userDao.delete(null));
        assertTrue(e.getMessage().contains(" is closed"));
    }

    private boolean isTimeMatch(User user1, Optional<User> user2) {
        Duration t = Duration.ofSeconds(1);
        return user2.filter(
                        user -> ChronoUnit.SECONDS.between(
                                user1.getCreationTime(), user.getCreationTime()
                        ) <= t.getSeconds())
                .isPresent();
    }
}

