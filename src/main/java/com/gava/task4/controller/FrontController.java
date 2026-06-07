package com.gava.task4.controller;

import com.gava.task4.command.Command;
import com.gava.task4.command.impl.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.templateresolver.WebApplicationTemplateResolver;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.Map;

@WebServlet("/app/*")
public class FrontController extends HttpServlet {
    private TemplateEngine templateEngine;
    private final Map<String, Command> commands = Map.of(
            "login", new LoginCommand(),
            "logout", new LogoutCommand(),
            "register", new RegisterCommand(),
            "products", new ProductsCommand(),
            "make-order", new MakeOrderCommand(),
            "orders", new OrdersCommand()
    );

    @Override
    public void init() {
        JakartaServletWebApplication application = JakartaServletWebApplication.buildApplication(getServletContext());
        WebApplicationTemplateResolver templateResolver = new WebApplicationTemplateResolver(application);
        templateResolver.setPrefix("/WEB-INF/templates/");
        templateResolver.setSuffix(".html");
        templateResolver.setCharacterEncoding("UTF-8");

        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(templateResolver);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    private void process(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String pathInfo = req.getPathInfo();
        String commandKey = (pathInfo != null && pathInfo.length() > 1) ? pathInfo.substring(1) : "home";

        Command command = commands.getOrDefault(commandKey, (r, res) -> "home");
        String view = command.execute(req, resp);

        if (view.startsWith("redirect:")) {
            resp.sendRedirect(req.getContextPath() + view.substring(9));
        } else {
            JakartaServletWebApplication application = JakartaServletWebApplication.buildApplication(getServletContext());
            IWebExchange webExchange = application.buildExchange(req, resp);
            WebContext context = new WebContext(webExchange);
            templateEngine.process(view, context, resp.getWriter());
        }
    }
}