package dao;

import models.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;
import dao.TestHibernateSFU;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import java.time.Duration;
import java.time.LocalDateTime;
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

        Duration t = Duration.ofSeconds(1);
        assertTrue(
                ChronoUnit.SECONDS
                        .between(user.getCreationTime(), opUser.get().getCreationTime()) <= t.getSeconds()
        );
    }

    @Test
    void saveTest_Invalid() {
        Exception e = assertThrows(Exception.class, () -> userDao.save(null));
        assertTrue(e.getMessage().contains("org.hibernate.resource.jdbc.internal.LogicalConnectionManage"));
    }

    @Test
    void findByIdTest_Invalid() {

    }
}

