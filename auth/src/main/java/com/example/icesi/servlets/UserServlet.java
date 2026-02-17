package com.example.icesi.servlets;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.icesi.views.UserView;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


import com.example.icesi.model.User;
import com.example.icesi.services.UserService;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.core.Application;

import org.jboss.weld.environment.deployment.discovery.ClassPathBeanArchiveScanner;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;


@WebServlet("/users")
public class UserServlet extends HttpServlet {
    private UserService service;
    private UserView view;
    private Gson encoder;

    @Override
    public void init() throws ServletException{
        service=new UserService();
        view = new UserView();
        encoder=new Gson();
        ApplicationContext context = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
        service = context.getBean(UserService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<User> users = service.getUsers();
        StringBuilder builder = new StringBuilder();
        builder.append("<html>");
        builder.append("<body>");
        builder.append(view.listUsers(users));
        builder.append("</body>");
        builder.append("</html>");

        resp.setContentType("text/html");
        resp.getWriter().println(builder.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        BufferedReader reader = req.getReader();

        String body ="";
        boolean end = false;
        while (!end){
            String current = reader.readLine();
            if(current==null){
                end =true;
            }else{
                body += current;
            }
        }

        Map<String,String> data = encoder.fromJson(body, HashMap.class);

    }
}
