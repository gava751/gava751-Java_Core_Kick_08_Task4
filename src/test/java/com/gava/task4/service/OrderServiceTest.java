package com.gava.task4.service;

import com.gava.task4.dao.OrderDao;
import com.gava.task4.dao.ProductDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private ProductDao productDao;
    private OrderDao orderDao;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        productDao = mock(ProductDao.class);
        orderDao = mock(OrderDao.class);
        orderService = new OrderService(orderDao, productDao);
    }

    @Test
    void testGetTotalPages() {
        when(productDao.countAll()).thenReturn(10);
        int limit = 4;

        int totalPages = orderService.getTotalPages(limit);

        assertEquals(3, totalPages);
    }

    @Test
    void testMakeOrder() {
        orderService.makeOrder(1L, 2L);
        verify(orderDao, times(1)).save(1L, 2L);
    }
}