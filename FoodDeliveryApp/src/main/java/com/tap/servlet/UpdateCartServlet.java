package com.tap.servlet;

import java.io.IOException;

import com.tap.DAO.CartDAO;
import com.tap.DAOimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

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

        try {

            int cartId =
                    Integer.parseInt(request.getParameter("id"));

            String action =
                    request.getParameter("action");

            if ("inc".equals(action)) {

                cartDAO.increaseQuantity(cartId);

            }
            else if ("dec".equals(action)) {

                cartDAO.decreaseQuantity(cartId);

            }

            response.sendRedirect("cart");

        }

        catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("cart");

        }

    }

}