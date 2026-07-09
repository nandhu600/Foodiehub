package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOimpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String address = req.getParameter("address");

        User user = new User();

        user.setUserName(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setAddress(address);
        user.setRole("Customer");

        user.setCreatedDate(
                new Timestamp(System.currentTimeMillis()));

        user.setLastLoginDate(
                new Timestamp(System.currentTimeMillis()));

        UserDAOImpl dao =
                new UserDAOImpl();
        System.out.println("Register Servlet Called");

        System.out.println("Username = " + username);
        System.out.println("Email = " + email);
        System.out.println("Calling addUser()");

        dao.addUser(user);

        resp.sendRedirect("login.jsp");
    }
}