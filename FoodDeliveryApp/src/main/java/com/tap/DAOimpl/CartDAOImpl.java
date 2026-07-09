package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.CartDAO;
import com.tap.model.CartItem;
import com.tap.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    private Connection con;

    public CartDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        String sql =
                "SELECT c.cartId, " +
                "c.menuId, " +
                "c.quantity, " +
                "m.restaurantId, " +
                "m.itemName, " +
                "m.price, " +
                "m.image " +
                "FROM cart c " +
                "INNER JOIN menu m ON c.menuId = m.menuId " +
                "WHERE c.userId=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setCartId(rs.getInt("cartId"));
                item.setMenuId(rs.getInt("menuId"));
                item.setName(rs.getString("itemName"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setImage(rs.getString("image"));
                item.setRestaurantId(rs.getInt("restaurantId"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean addToCart(int userId, int menuId) {

        try {

            String check =
                "SELECT cartId, quantity FROM cart WHERE userId=? AND menuId=?";

            PreparedStatement ps = con.prepareStatement(check);

            ps.setInt(1, userId);
            ps.setInt(2, menuId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int cartId = rs.getInt("cartId");

                PreparedStatement update = con.prepareStatement(
                        "UPDATE cart SET quantity = quantity + 1 WHERE cartId=?");

                update.setInt(1, cartId);

                return update.executeUpdate() > 0;
            }

            PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO cart(userId,menuId,quantity) VALUES(?,?,1)");

            insert.setInt(1, userId);
            insert.setInt(2, menuId);

            return insert.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean increaseQuantity(int cartId) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE cart SET quantity = quantity + 1 WHERE cartId=?");

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean decreaseQuantity(int cartId) {

        try {

            PreparedStatement check = con.prepareStatement(
                    "SELECT quantity FROM cart WHERE cartId=?");

            check.setInt(1, cartId);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                int qty = rs.getInt("quantity");

                if (qty > 1) {

                    PreparedStatement update = con.prepareStatement(
                            "UPDATE cart SET quantity = quantity - 1 WHERE cartId=?");

                    update.setInt(1, cartId);

                    return update.executeUpdate() > 0;

                } else {

                    PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM cart WHERE cartId=?");

                    delete.setInt(1, cartId);

                    return delete.executeUpdate() > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean removeItem(int cartId) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM cart WHERE cartId=?");

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean clearCart(int userId) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM cart WHERE userId=?");

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}