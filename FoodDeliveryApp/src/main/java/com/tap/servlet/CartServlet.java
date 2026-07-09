package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAO.CartDAO;
import com.tap.DAOimpl.CartDAOImpl;
import com.tap.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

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

        // Check whether user is logged in
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect("login.jsp");
            return;

        }

        int userId = (Integer) session.getAttribute("userId");

        System.out.println("==================================");
        System.out.println("Logged User ID : " + userId);

        // Fetch cart items from database
        List<CartItem> cartItems = cartDAO.getCartItems(userId);

        System.out.println("Cart Size : " + cartItems.size());

        // Calculate Grand Total
        double grandTotal = 0;

        for (CartItem item : cartItems) {

            grandTotal += item.getTotal();

        }

        System.out.println("Grand Total : " + grandTotal);
        System.out.println("==================================");

        // Send data to JSP
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("grandTotal", grandTotal);

        // Open cart page
        request.getRequestDispatcher("cart.jsp")
               .forward(request, response);
    }
}