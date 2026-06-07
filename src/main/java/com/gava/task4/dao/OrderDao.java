package com.gava.task4.dao;

import com.gava.task4.exception.AppException;
import com.gava.task4.model.OrderDto;
import com.gava.task4.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    private static final String INSERT_ORDER = "INSERT INTO orders (user_id, product_id) VALUES (?, ?)";
    private static final String FIND_BY_USER = "SELECT o.id, p.name, p.price, o.order_date " +
            "FROM orders o JOIN products p ON o.product_id = p.id WHERE o.user_id = ? ORDER BY o.order_date DESC";

    public void save(Long userId, Long productId) {
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(INSERT_ORDER)) {
            statement.setLong(1, userId);
            statement.setLong(2, productId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
    }

    public List<OrderDto> findByUserId(Long userId) {
        List<OrderDto> orders = new ArrayList<>();
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(FIND_BY_USER)) {
            statement.setLong(1, userId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                orders.add(new OrderDto(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getBigDecimal("price"),
                        resultSet.getTimestamp("order_date")
                ));
            }
        } catch (SQLException e) {
            throw new AppException("Error findingById", e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
        return orders;
    }
}