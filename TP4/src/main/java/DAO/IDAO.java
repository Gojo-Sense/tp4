package DAO;

import java.util.List;

public interface IDAO<T> {
    boolean create(T entity);
    boolean delete(T entity);
    boolean update(T entity);
    T findById(int id);
    List<T> findAll();
}