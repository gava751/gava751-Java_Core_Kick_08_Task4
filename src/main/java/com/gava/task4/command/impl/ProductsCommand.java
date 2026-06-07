package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductsCommand implements Command {
    private final OrderService orderService = new OrderService();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        int page = 1;
        int limit = 4;

        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException ignored) {
            }
        }

        request.setAttribute("products", orderService.getProducts(limit, (page - 1) * limit));
        request.setAttribute("totalPages", orderService.getTotalPages(limit));
        request.setAttribute("currentPage", page);

        return "products";
    }
}