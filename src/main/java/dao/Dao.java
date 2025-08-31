package dao;


import java.util.List;
import java.util.Optional;

public interface Dao<T, Id> {
    void save(T entity);
    void update(T entity);
    void delete(T entity);
    Optional<T> findById(Id id);
    List<T> findAll();
}
