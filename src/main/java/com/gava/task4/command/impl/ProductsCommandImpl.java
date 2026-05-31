package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.dao.ProductDao;
import com.gava.task4.model.Product;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

public class ProductsCommandImpl implements Command {
    private final ProductDao productDao = new ProductDao();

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

        int offset = (page - 1) * limit;
        List<Product> products = productDao.findAll(limit, offset);
        int totalProducts = productDao.countAll();
        int totalPages = (int) Math.ceil((double) totalProducts / limit);

        request.setAttribute("products", products);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);

        return "products";
    }
}