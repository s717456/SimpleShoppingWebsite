package backEnd.util;

import java.util.LinkedHashMap;
import java.util.Map;

import backEnd.entity.CartItem;
import jakarta.servlet.http.HttpSession;

public class CartUtil {
    @SuppressWarnings("unchecked")
    public static Map<Integer, CartItem> getCart(HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    public static int getTotal(Map<Integer, CartItem> cart) {
        int total = 0;
        for (CartItem item : cart.values()) {
            total += item.getSubTotal();
        }
        return total;
    }
}
