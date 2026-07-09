package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    private Connection connection;

    public RestaurantDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // =========================
    // ADD RESTAURANT
    // =========================

    @Override
    public void addRestaurant(Restaurant restaurant) {

        String query =
        "INSERT INTO Restaurant(name,cuisineType,deliveryTime,address,adminUserId,rating,isActive,image) VALUES(?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserId());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());
            pstmt.setString(8, restaurant.getImage());

            int rows = pstmt.executeUpdate();

            System.out.println("Restaurant Added Successfully");
            System.out.println("Rows Inserted = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // GET SINGLE RESTAURANT
    // =========================

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        try {

            String query =
            "SELECT * FROM Restaurant WHERE restaurantId=?";

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(
                        rs.getInt("restaurantId"));

                restaurant.setName(
                        rs.getString("name"));

                restaurant.setCuisineType(
                        rs.getString("cuisineType"));

                restaurant.setDeliveryTime(
                        rs.getInt("deliveryTime"));

                restaurant.setAddress(
                        rs.getString("address"));

                restaurant.setAdminUserId(
                        rs.getInt("adminUserId"));

                restaurant.setRating(
                        rs.getDouble("rating"));

                restaurant.setActive(
                        rs.getBoolean("isActive"));

                restaurant.setImage(
                        rs.getString("image"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    // =========================
    // GET ALL RESTAURANTS
    // =========================

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants =
                new ArrayList<>();

        try {

            String query =
            "SELECT * FROM Restaurant";

            Statement stmt =
                    connection.createStatement();

            ResultSet rs =
                    stmt.executeQuery(query);

            while(rs.next()) {

                Restaurant restaurant =
                        new Restaurant();

                restaurant.setRestaurantId(
                        rs.getInt("restaurantId"));

                restaurant.setName(
                        rs.getString("name"));

                restaurant.setCuisineType(
                        rs.getString("cuisineType"));

                restaurant.setDeliveryTime(
                        rs.getInt("deliveryTime"));

                restaurant.setAddress(
                        rs.getString("address"));

                restaurant.setAdminUserId(
                        rs.getInt("adminUserId"));

                restaurant.setRating(
                        rs.getDouble("rating"));

                restaurant.setActive(
                        rs.getBoolean("isActive"));

                restaurant.setImage(
                        rs.getString("image"));

                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurants;
    }

    // =========================
    // UPDATE RESTAURANT
    // =========================

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        String query =
        "UPDATE Restaurant SET name=?, cuisineType=?, deliveryTime=?, address=?, adminUserId=?, rating=?, isActive=?, image=? WHERE restaurantId=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserId());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());
            pstmt.setString(8, restaurant.getImage());
            pstmt.setInt(9, restaurant.getRestaurantId());

            int rows = pstmt.executeUpdate();

            System.out.println("Restaurant Updated Successfully");
            System.out.println("Rows Updated = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // DELETE RESTAURANT
    // =========================

    @Override
    public void deleteRestaurant(int restaurantId) {

        String query =
        "DELETE FROM Restaurant WHERE restaurantId=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, restaurantId);

            int rows = pstmt.executeUpdate();

            System.out.println("Restaurant Deleted Successfully");
            System.out.println("Rows Deleted = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}