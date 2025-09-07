package dao;

import models.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import utils.HibernateSessionFactoryUtil;

import jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import java.util.Optional;

public class UserDao implements Dao<User, Long> {
    private final SessionFactory sessionFactory;


    public UserDao() {
        this(HibernateSessionFactoryUtil.getSessionFactory());
    }

    public UserDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void save(User user) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            System.err.println("Ошибка, объект не добавлен в базу данных: " + e.getMessage());
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        try(Session session = sessionFactory.openSession()) {
            return Optional.ofNullable(session.find(User.class, id));
        } catch (Exception e) {
            System.err.println("Ошибка при поиске объекта по Id: " + e.getMessage());
        }
        return  Optional.empty();
    }

    @Override
    public List<User> findAll() {
        try(Session session = sessionFactory.openSession()) {
            CriteriaQuery<User> cq = session.getCriteriaBuilder().createQuery(User.class);
            cq.from(User.class);
            return session.createQuery(cq).getResultList();
        }   catch (Exception e) {
            System.err.println("Ошибка при получении списка объектов: " + e.getMessage());
        }
        return  null;
    }

    @Override
    public void update(User user) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(user);
            transaction.commit();
        }  catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            System.err.println("Ошибка при обновлении объекта: " + e.getMessage());
        }
    }

    @Override
    public void delete(User user) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.remove(user);
            transaction.commit();
        }   catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            System.err.println("Ошибка при удалении объекта: " + e.getMessage());
        }
    }

}
