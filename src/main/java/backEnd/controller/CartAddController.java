package backEnd.controller;

import java.io.IOException;
import java.util.Map;

import backEnd.dao.impl.ProductDaoImpl;
import backEnd.entity.CartItem;
import backEnd.entity.Product;
import backEnd.util.CartUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart/add")
public class CartAddController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            if (quantity <= 0) quantity = 1;

            Product product = new ProductDaoImpl().findById(productId);
            if (product != null) {
                Map<Integer, CartItem> cart = CartUtil.getCart(request.getSession());
                CartItem item = cart.get(productId);
                if (item == null) {
                    cart.put(productId, new CartItem(product, quantity));
                } else {
                    item.setQuantity(item.getQuantity() + quantity);
                }
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
