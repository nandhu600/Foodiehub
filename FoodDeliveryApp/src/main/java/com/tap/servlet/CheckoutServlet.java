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

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private CartDAO cartDAO;

    @Override
    public void init() {
        cartDAO = new CartDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        loadCheckout(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        loadCheckout(request, response);
    }

    private void loadCheckout(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	System.out.println("******** CheckoutServlet Executed ********");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        System.out.println("CHECKOUT USER ID = " + userId);

        List<CartItem> cartItems = cartDAO.getCartItems(userId);
        
        System.out.println("CART SIZE = " + cartItems.size());

        for(CartItem item : cartItems){
            System.out.println(
                item.getName() + " - " + item.getQuantity()
            );
        }

        double grandTotal = 0;

        for (CartItem item : cartItems) {
            grandTotal += item.getTotal();
        }

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("grandTotal", grandTotal);

        request.getRequestDispatcher("checkout.jsp")
               .forward(request, response);
    }
}