package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.dao.UserDao;
import com.gava.task4.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginCommandImpl implements Command {
    private final UserDao userDao = new UserDao();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        if ("POST".equalsIgnoreCase(request.getMethod())) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");

            Optional<User> optionalUser = userDao.findByUsername(user);
            if (optionalUser.isPresent() && optionalUser.get().getPassword().equals(pass)) {
                HttpSession session = request.getSession();
                session.setAttribute("user", optionalUser.get());
                return "redirect:/app/home";
            }
            request.setAttribute("error", "Invalid credentials");
        }
        return "login";
    }
}