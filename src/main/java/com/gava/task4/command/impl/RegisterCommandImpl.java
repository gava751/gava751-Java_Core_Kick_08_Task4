package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.dao.UserDao;
import com.gava.task4.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterCommandImpl implements Command {
    private final UserDao userDao = new UserDao();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        if ("POST".equalsIgnoreCase(request.getMethod())) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");

            if (user == null || user.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
                request.setAttribute("error", "Fields cannot be empty");
                return "register";
            }

            if (userDao.findByUsername(user).isPresent()) {
                request.setAttribute("error", "Username already exists");
                return "register";
            }

            User newUser = new User(null, user, pass, "USER");
            userDao.save(newUser);
            return "redirect:/app/login";
        }
        return "register";
    }
}