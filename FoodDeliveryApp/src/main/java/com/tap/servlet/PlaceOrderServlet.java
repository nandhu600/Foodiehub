package com.tap.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.tap.DAO.CartDAO;
import com.tap.DAOimpl.CartDAOImpl;
import com.tap.model.CartItem;
import com.tap.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session = request.getSession(false);

            if(session == null || session.getAttribute("userId")==null){

                response.sendRedirect("login.jsp");
                return;

            }

            int userId = (Integer) session.getAttribute("userId");

            String customerName = request.getParameter("customerName");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String paymentMode = request.getParameter("paymentMode");

            CartDAO cartDAO = new CartDAOImpl();

            List<CartItem> cartItems = cartDAO.getCartItems(userId);

            double grandTotal = 0;

            for(CartItem item : cartItems){

                grandTotal += item.getTotal();

            }

            Connection con = DBConnection.getConnection();

            // Insert Order

            String orderSql =
            		"INSERT INTO ordertable(userId, restaurantId, orderDate, totalAmount, status, paymentMethod) VALUES (?, ?, NOW(), ?, ?, ?)";
            		PreparedStatement ps =
            		con.prepareStatement(orderSql,
            		PreparedStatement.RETURN_GENERATED_KEYS);

            		int restaurantId = cartItems.get(0).getRestaurantId();

            		ps.setInt(1, userId);
            		ps.setInt(2, restaurantId);
            		ps.setDouble(3, grandTotal + 20);
            		ps.setString(4, "Placed");
            		ps.setString(5, paymentMode);
            		System.out.println("Restaurant ID = " + restaurantId);
            		System.out.println("Payment Mode = " + paymentMode);
            		System.out.println("Grand Total = " + (grandTotal + 20));
                    ps.executeUpdate();
                   

            ResultSet rs = ps.getGeneratedKeys();

            int orderId = 0;

            if(rs.next()){

                orderId = rs.getInt(1);

            }

            // Insert Order Items

            String itemSql =
            		"INSERT INTO orderitem(orderId, menuId, quantity, itemTotal) VALUES (?, ?, ?, ?)";

            PreparedStatement itemPs =
                    con.prepareStatement(itemSql);

            for(CartItem item : cartItems){

                itemPs.setInt(1, orderId);
                itemPs.setInt(2, item.getMenuId());
                itemPs.setInt(3, item.getQuantity());
                itemPs.setDouble(4, item.getTotal());

                itemPs.executeUpdate();

            }

            // Clear Cart

            cartDAO.clearCart(userId);

            session.setAttribute("subtotal", grandTotal);
            session.setAttribute("deliveryFee", 40.0);
            session.setAttribute("gst", 10.0);
            session.setAttribute("grandTotal", grandTotal + 20);

            response.sendRedirect("orderSuccess.jsp");

        }
        catch(Exception e){

            e.printStackTrace();

            response.setContentType("text/html");

            response.getWriter().println("<h2>Order Failed</h2>");
            response.getWriter().println("<pre>");
            e.printStackTrace(response.getWriter());
            response.getWriter().println("</pre>");

        }
    }

}