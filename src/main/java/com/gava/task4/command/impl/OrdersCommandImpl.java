package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.dao.OrderDao;
import com.gava.task4.model.OrderDto;
import com.gava.task4.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.List;

public class OrdersCommandImpl implements Command {
    private final OrderDao orderDao = new OrderDao();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return "redirect:/app/login";
        }

        User user = (User) session.getAttribute("user");
        List<OrderDto> orders = orderDao.findByUserId(user.getId());
        request.setAttribute("orders", orders);

        return "orders";
    }
}