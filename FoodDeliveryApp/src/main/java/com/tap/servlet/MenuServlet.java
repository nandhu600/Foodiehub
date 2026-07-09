package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimpl.MenuDAOimpl;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int restaurantId =
                Integer.parseInt(
                req.getParameter("restaurantId"));

        MenuDAOimpl dao = new MenuDAOimpl();

        List<Menu> menuList =
                dao.getMenuByRestaurant(restaurantId);

        req.setAttribute("menus", menuList);

        req.getRequestDispatcher("menu.jsp")
                .forward(req, resp);
    }
}