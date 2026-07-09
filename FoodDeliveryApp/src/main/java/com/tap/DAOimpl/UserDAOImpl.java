package com.tap.DAOimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    private Connection connection;

    public UserDAOImpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public void addUser(User user) {

        String query =
        "INSERT INTO User(username,password,email,address,role,createDate,lastLoginDate) VALUES(?,?,?,?,?,?,?)";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1, user.getUserName());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getRole());
            pstmt.setTimestamp(6, user.getCreatedDate());
            pstmt.setTimestamp(7, user.getLastLoginDate());
            int rows = pstmt.executeUpdate();

            System.out.println("Rows Inserted = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public User getUser(int userId) {

        User user = null;

        try {

            String query =
                    "SELECT * FROM User WHERE userId=?";

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setUserName(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setCreatedDate(rs.getTimestamp("createDate"));
                user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public void updateUser(User user) {

        String query =
        "UPDATE User SET username=?,password=?,email=?,address=?,role=? WHERE userId=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1, user.getUserName());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getRole());
            pstmt.setInt(6, user.getUserId());

            pstmt.executeUpdate();

            System.out.println("User Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteUser(int userId) {

        try {

            String query =
                    "DELETE FROM User WHERE userId=?";

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            pstmt.executeUpdate();

            System.out.println("User Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public User getUserByEmail(String email) {

        User user = null;

        try {

            String query = "SELECT * FROM User WHERE email=?";

            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, email);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setUserName(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try {

            String query = "SELECT * FROM User";

            Statement stmt = connection.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setUserName(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setCreatedDate(rs.getTimestamp("createDate"));
                user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));

                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}