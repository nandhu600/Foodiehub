package com.tap.servlet;

import java.io.IOException;

import com.tap.DAO.CartDAO;
import com.tap.DAOimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;


    @Override
    public void init() throws ServletException {

        cartDAO = new CartDAOImpl();

    }


    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session = request.getSession(false);


        if(session == null || session.getAttribute("userId") == null){

            response.sendRedirect("login.jsp");
            return;

        }


        int userId = (Integer) session.getAttribute("userId");


        int menuId = Integer.parseInt(request.getParameter("menuId"));


        boolean status = cartDAO.addToCart(userId, menuId);


        if(status){

            response.sendRedirect("cart");

        }
        else{

            response.getWriter().println("Unable to add item.");

        }

    }



    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {


        doGet(request, response);

    }

}