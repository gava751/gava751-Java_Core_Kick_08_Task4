package com.gava.task4.command.impl;

import com.gava.task4.command.Command;
import com.gava.task4.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterCommand implements Command {
    private final UserService userService = new UserService();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        if ("POST".equalsIgnoreCase(request.getMethod())) {
            String user = request.getParameter("username");
            String pass = request.getParameter("password");
            if (userService.register(user, pass)) {
                return "redirect:/app/login";
            }
            request.setAttribute("error", "Registration failed (user may exist)");
        }
        return "register";
    }
}