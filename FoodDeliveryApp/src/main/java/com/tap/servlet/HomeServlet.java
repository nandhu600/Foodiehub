package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAOimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDAOImpl restaurantDAO;

    @Override
    public void init() throws ServletException {
        restaurantDAO = new RestaurantDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            List<Restaurant> restaurants =
                    restaurantDAO.getAllRestaurants();

            String search = request.getParameter("search");

            if (search != null && !search.trim().isEmpty()) {

                List<Restaurant> filteredRestaurants =
                        new ArrayList<>();

                for (Restaurant r : restaurants) {

                    if (r.getName().toLowerCase().contains(search.toLowerCase())
                            || r.getCuisineType().toLowerCase().contains(search.toLowerCase())
                            || r.getAddress().toLowerCase().contains(search.toLowerCase())) {

                        filteredRestaurants.add(r);
                    }
                }

                restaurants = filteredRestaurants;
            }

            System.out.println("==============================");
            System.out.println("Restaurants Found : " + restaurants.size());
            System.out.println("==============================");

            request.setAttribute("restaurants", restaurants);

            request.getRequestDispatcher("home.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.setContentType("text/html");
            response.getWriter().println("<h2>Application Error</h2>");
            response.getWriter().println("<pre>");
            e.printStackTrace(response.getWriter());
            response.getWriter().println("</pre>");
        }
    }
}