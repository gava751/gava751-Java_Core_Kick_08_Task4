package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.model.User;
import com.gava.task4.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginCommand implements Command {
    private final UserService userService = new UserService();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        if ("POST".equalsIgnoreCase(request.getMethod())) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");

            Optional<User> optionalUser = userService.login(user, pass);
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