
package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.CartItem;

public class CartRepository {

    private Map<Integer, List<CartItem>> cartMap = new HashMap<>();

    public List<CartItem> getCartItems(int customerId) {
        return cartMap.computeIfAbsent(
                customerId, id -> new ArrayList<>());
    }

    public CartItem getCartItemById(int customerId, int productId) {

        return getCartItems(customerId).stream()
                .filter(item -> item.getProductId() == productId)
                .findFirst()
                .orElse(null);
    }

    public void addCartItem(int customerId, CartItem cartItem) {
        getCartItems(customerId).add(cartItem);
    }

    public boolean removeCartItem(int customerId, int productId) {

        return getCartItems(customerId)
                .removeIf(item -> item.getProductId() == productId);
    }

}
