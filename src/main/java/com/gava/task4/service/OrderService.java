package com.gava.task4.service;

import com.gava.task4.dao.OrderDao;
import com.gava.task4.dao.ProductDao;
import com.gava.task4.model.OrderDto;
import com.gava.task4.model.Product;

import java.util.List;

public class OrderService {
    private final OrderDao orderDao;
    private final ProductDao productDao;

    public OrderService() {
        this.orderDao = new OrderDao();
        this.productDao = new ProductDao();
    }

    public OrderService(OrderDao orderDao, ProductDao productDao) {
        this.orderDao = orderDao;
        this.productDao = productDao;
    }

    public List<Product> getProducts(int limit, int offset) {
        return productDao.findAll(limit, offset);
    }

    public int getTotalPages(int limit) {
        int totalProducts = productDao.countAll();
        return (int) Math.ceil((double) totalProducts / limit);
    }

    public void makeOrder(Long userId, Long productId) {
        orderDao.save(userId, productId);
    }

    public List<OrderDto> getUserOrders(Long userId) {
        return orderDao.findByUserId(userId);
    }
}