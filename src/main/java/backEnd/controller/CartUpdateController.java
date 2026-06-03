package backEnd.controller;

import java.io.IOException;
import java.util.Map;

import backEnd.entity.CartItem;
import backEnd.util.CartUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart/update")
public class CartUpdateController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            Map<Integer, CartItem> cart = CartUtil.getCart(request.getSession());
            CartItem item = cart.get(productId);
            if (item != null) {
                if (quantity <= 0) cart.remove(productId);
                else item.setQuantity(quantity);
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
