package com.tap.DAO;

import java.util.List;
import com.tap.model.OrderTable;

public interface OrderDAO {

    int placeOrder(OrderTable order);

    List<OrderTable> getOrdersByUser(int userId);
   

    OrderTable getOrder(int orderId);
}