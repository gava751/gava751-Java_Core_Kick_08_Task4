package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.model.User;
import com.gava.task4.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MakeOrderCommand implements Command {
    private final OrderService orderService = new OrderService();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return "redirect:/app/login";
        }

        if ("POST".equalsIgnoreCase(request.getMethod())) {
            User user = (User) session.getAttribute("user");
            String productIdStr = request.getParameter("productId");

            if (productIdStr != null) {
                try {
                    Long productId = Long.parseLong(productIdStr);
                    orderService.makeOrder(user.getId(), productId);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return "redirect:/app/orders";
    }
}