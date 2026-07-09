package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.model.OrderTable;
import com.tap.util.DBConnection;


public class OrderDAOImpl implements OrderDAO {


    private Connection con;


    public OrderDAOImpl() {

        con = DBConnection.getConnection();

    }



    @Override
    public int placeOrder(OrderTable order) {


        int orderId = 0;


        try {


            String sql = 
            "INSERT INTO ordertable(userId, restaurantId, orderDate, totalAmount, status, paymentMethod) VALUES(?,?,?,?,?,?)";


            PreparedStatement ps = 
            con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);



            ps.setInt(1, order.getUserId());

            ps.setInt(2, order.getRestaurantId());

            ps.setTimestamp(3, order.getOrderDate());

            ps.setDouble(4, order.getTotalAmount());

            ps.setString(5, order.getStatus());

            ps.setString(6, order.getPaymentMethod());



            ps.executeUpdate();



            ResultSet rs = ps.getGeneratedKeys();


            if(rs.next()) {

                orderId = rs.getInt(1);

            }



        }
        catch(Exception e) {

            e.printStackTrace();

        }



        return orderId;

    }




    @Override
    public List<OrderTable> getOrdersByUser(int userId) {


        List<OrderTable> orders = new ArrayList<>();


        try {


            String sql =
            "SELECT * FROM ordertable WHERE userId=? ORDER BY orderDate DESC";



            PreparedStatement ps = con.prepareStatement(sql);


            ps.setInt(1, userId);



            ResultSet rs = ps.executeQuery();



            while(rs.next()) {


                OrderTable order = new OrderTable();



                order.setOrderId(
                rs.getInt("orderId"));



                order.setUserId(
                rs.getInt("userId"));



                order.setRestaurantId(
                rs.getInt("restaurantId"));



                order.setOrderDate(
                rs.getTimestamp("orderDate"));



                order.setTotalAmount(
                rs.getDouble("totalAmount"));



                order.setStatus(
                rs.getString("status"));



                order.setPaymentMethod(
                rs.getString("paymentMethod"));



                orders.add(order);


            }



        }
        catch(Exception e) {

            e.printStackTrace();

        }



        return orders;

    }





    @Override
    public OrderTable getOrder(int orderId) {


        OrderTable order = null;



        try {


            String sql =
            "SELECT * FROM ordertable WHERE orderId=?";



            PreparedStatement ps = con.prepareStatement(sql);



            ps.setInt(1, orderId);



            ResultSet rs = ps.executeQuery();



            if(rs.next()) {



                order = new OrderTable();



                order.setOrderId(
                rs.getInt("orderId"));



                order.setUserId(
                rs.getInt("userId"));



                order.setRestaurantId(
                rs.getInt("restaurantId"));



                order.setOrderDate(
                rs.getTimestamp("orderDate"));



                order.setTotalAmount(
                rs.getDouble("totalAmount"));



                order.setStatus(
                rs.getString("status"));



                order.setPaymentMethod(
                rs.getString("paymentMethod"));



            }


        }
        catch(Exception e) {

            e.printStackTrace();

        }



        return order;

    }


}