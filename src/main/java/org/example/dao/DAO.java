package org.example.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface DAO<T> {
    Optional<T>save(T t) throws SQLException;
    Optional<T>updateFromGenero(String nuevo, String antiguo) throws SQLException;
    Integer numOfPeliculas() throws SQLException;
//    Optional<T>delete(T t);
//    List<T> findAll();
//    Optional<T> findById(Integer id) throws SQLException;

}
