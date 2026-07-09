package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.DAO.OrderDAO;
import com.tap.DAOimpl.OrderDAOImpl;
import com.tap.model.OrderTable;


@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, 
                        HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session = request.getSession();


        Integer userId = (Integer) session.getAttribute("userId");


        if(userId == null){

            response.sendRedirect("login.jsp");
            return;

        }


        OrderDAO dao = new OrderDAOImpl();


        List<OrderTable> orders = dao.getOrdersByUser(userId);


        request.setAttribute("orders", orders);


        request.getRequestDispatcher("orders.jsp")
               .forward(request, response);


    }

}