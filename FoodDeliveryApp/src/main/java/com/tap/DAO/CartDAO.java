package com.tap.DAO;

import java.util.List;
import com.tap.model.CartItem;

public interface CartDAO {

    List<CartItem> getCartItems(int userId);

    boolean addToCart(int userId, int menuId);

    boolean increaseQuantity(int cartId);

    boolean decreaseQuantity(int cartId);

    boolean removeItem(int cartId);

    boolean clearCart(int userId);

}