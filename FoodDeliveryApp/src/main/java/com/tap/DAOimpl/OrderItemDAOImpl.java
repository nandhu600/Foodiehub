package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;

import com.tap.DAO.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    Connection con;

    public OrderItemDAOImpl() {

        con = DBConnection.getConnection();

    }

    @Override
    public boolean addOrderItem(OrderItem item) {

        try {

            String sql =
            "INSERT INTO orderitem(orderId,menuId,quantity,itemTotal) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getItemTotal());

            return ps.executeUpdate() > 0;

        }
        catch(Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    @Override
    public List<OrderItem> getOrderItems(int orderId) {

        List<OrderItem> list = new ArrayList<>();

        try {

            String sql =
            "SELECT * FROM orderitem WHERE orderId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("orderItemId"));
                item.setOrderId(rs.getInt("orderId"));
                item.setMenuId(rs.getInt("menuId"));
                item.setQuantity(rs.getInt("quantity"));
                item.setItemTotal(rs.getDouble("itemTotal"));

                list.add(item);
            }

        }
        catch(Exception e) {

            e.printStackTrace();

        }

        return list;
    }
}