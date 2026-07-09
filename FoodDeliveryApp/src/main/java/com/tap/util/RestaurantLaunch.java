package com.tap.util;

import java.util.List;

import com.tap.DAOimpl.RestaurantDAOImpl;
import com.tap.DAOimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

public class RestaurantLaunch {

    public static void main(String[] args) {

        RestaurantDAOImpl dao =
                new RestaurantDAOImpl();

        // INSERT TEST

        Restaurant restaurant =
                new Restaurant();

        restaurant.setName("Dominos");
        restaurant.setCuisineType("Pizza");
        restaurant.setDeliveryTime(30);
        restaurant.setAddress("Bangalore");
        restaurant.setAdminUserId(1);
        restaurant.setRating(4.5);
        restaurant.setActive(true);

        dao.addRestaurant(restaurant);

        // FETCH ONE

        Restaurant r =
                dao.getRestaurant(1);

        if (r != null) {

            System.out.println("Restaurant Found");

            System.out.println(
                    r.getRestaurantId());

            System.out.println(
                    r.getName());

            System.out.println(
                    r.getCuisineType());

            System.out.println(
                    r.getRating());
        }

        // FETCH ALL

        List<Restaurant> restaurants =
                dao.getAllRestaurants();

        System.out.println("\nAll Restaurants\n");

        for (Restaurant res : restaurants) {

            System.out.println(
                    res.getRestaurantId()
                    + " "
                    + res.getName()
                    + " "
                    + res.getCuisineType()
                    + " "
                    + res.getRating());
        }
    }
}