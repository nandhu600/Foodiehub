package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOimpl implements MenuDAO {

    private Connection connection;

    public MenuDAOimpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public void addMenu(Menu menu) {

        String query = "INSERT INTO Menu (restaurantId, itemName, description, price, isAvailable, category, createdAt, updatedAt, deletedAt, image) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getCategory());

            pstmt.setTimestamp(7, new Timestamp(menu.getCreatedAt().getTime()));
            pstmt.setTimestamp(8, new Timestamp(menu.getUpdatedAt().getTime()));

            if (menu.getDeletedAt() != null) {
                pstmt.setTimestamp(9, new Timestamp(menu.getDeletedAt().getTime()));
            } else {
                pstmt.setNull(9, Types.TIMESTAMP);
            }

            pstmt.setString(10, menu.getImage());

            pstmt.executeUpdate();   // IMPORTANT

            System.out.println("Menu Item Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Menu getMenu(int menuId) {

        Menu menu = null;

        try {

            String query = "SELECT * FROM Menu WHERE menuId=?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, menuId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setCategory(rs.getString("category"));
                menu.setCreatedAt(rs.getTimestamp("createdAt"));
                menu.setUpdatedAt(rs.getTimestamp("updatedAt"));
                menu.setDeletedAt(rs.getTimestamp("deletedAt"));
                menu.setImage(rs.getString("image"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menu;
    }

    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menuList = new ArrayList<>();

        try {

            String query = "SELECT * FROM Menu";

            Statement stmt = connection.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setCategory(rs.getString("category"));
                menu.setCreatedAt(rs.getTimestamp("createdAt"));
                menu.setUpdatedAt(rs.getTimestamp("updatedAt"));
                menu.setDeletedAt(rs.getTimestamp("deletedAt"));
                menu.setImage(rs.getString("image"));

                menuList.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }

    @Override
    public List<Menu> getMenuByRestaurant(int restaurantId) {

        List<Menu> menuList = new ArrayList<>();

        try {

            String query = "SELECT * FROM Menu WHERE restaurantId=?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setCategory(rs.getString("category"));
                menu.setCreatedAt(rs.getTimestamp("createdAt"));
                menu.setUpdatedAt(rs.getTimestamp("updatedAt"));
                menu.setDeletedAt(rs.getTimestamp("deletedAt"));
                menu.setImage(rs.getString("image"));

                menuList.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }

    @Override
    public void updateMenu(Menu menu) {

        String query = "UPDATE Menu SET restaurantId=?, itemName=?, description=?, price=?, isAvailable=?, category=?, updatedAt=?, image=? WHERE menuId=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getCategory());
            pstmt.setTimestamp(7, new Timestamp(menu.getUpdatedAt().getTime()));
            pstmt.setString(8, menu.getImage());
            pstmt.setInt(9, menu.getMenuId());

            pstmt.executeUpdate();

            System.out.println("Menu Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMenu(int menuId) {

        try {

            String query = "DELETE FROM Menu WHERE menuId=?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, menuId);

            pstmt.executeUpdate();

            System.out.println("Menu Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}