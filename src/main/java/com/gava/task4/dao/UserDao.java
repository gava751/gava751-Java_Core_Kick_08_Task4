package com.gava.task4.dao;

import com.gava.task4.exception.AppException;
import com.gava.task4.model.User;
import com.gava.task4.pool.ConnectionPool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserDao {
    private static final Logger log = LoggerFactory.getLogger(UserDao.class);
    private static final String FIND_BY_USERNAME = "SELECT * FROM users WHERE username = ?";
    private static final String SAVE_USER = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

    public Optional<User> findByUsername(String username) {
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(FIND_BY_USERNAME)) {
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return Optional.of(new User(
                        resultSet.getLong("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password"),
                        resultSet.getString("role")
                ));
            }
        } catch (SQLException e) {
            log.error("Error finding user by username", e);
            throw new AppException("Error finding user by username", e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
        return Optional.empty();
    }

    public boolean save(User user) {
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(SAVE_USER)) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getPassword());
            statement.setString(3, user.getRole());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            log.error("Error saving user", e);
            throw new RuntimeException(e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
    }
}