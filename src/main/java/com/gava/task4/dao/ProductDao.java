package com.gava.task4.dao;

import com.gava.task4.exception.AppException;
import com.gava.task4.model.Product;
import com.gava.task4.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    private static final String FIND_ALL_PAGINATED = "SELECT * FROM products LIMIT ? OFFSET ?";
    private static final String COUNT_ALL = "SELECT COUNT(*) FROM products";

    public List<Product> findAll(int limit, int offset) {
        List<Product> products = new ArrayList<>();
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(FIND_ALL_PAGINATED)) {
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                products.add(new Product(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getBigDecimal("price")
                ));
            }
        } catch (SQLException e) {
            throw new AppException("Error while finding products", e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
        return products;
    }

    public int countAll() {
        Connection connection = ConnectionPool.INSTANCE.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(COUNT_ALL)) {
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }
        } catch (SQLException e) {
            throw new AppException("Error while counting products", e);
        } finally {
            ConnectionPool.INSTANCE.releaseConnection(connection);
        }
        return 0;
    }
}