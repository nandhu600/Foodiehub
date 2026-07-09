package com.tap.util;

import java.sql.Timestamp;

import com.tap.DAOimpl.UserDAOImpl;
import com.tap.model.User;

public class Launch {

    public static void main(String[] args) {

        UserDAOImpl udao = new UserDAOImpl();

        User user = new User();

        user.setUserName("Nandini");
        user.setPassword("12345");
        user.setEmail("nandini@gmail.com");
        user.setAddress("Bangalore");
        user.setRole("Customer");

        user.setCreatedDate(
                new Timestamp(System.currentTimeMillis()));

        user.setLastLoginDate(
                new Timestamp(System.currentTimeMillis()));

        udao.addUser(user);

        System.out.println("User Added Successfully");
    }
}