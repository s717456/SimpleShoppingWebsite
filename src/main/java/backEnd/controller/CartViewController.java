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

@WebServlet("/cart")
public class CartViewController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<Integer, CartItem> cart = CartUtil.getCart(request.getSession());
        request.setAttribute("cart", cart);
        request.setAttribute("total", CartUtil.getTotal(cart));
        request.getRequestDispatcher("/frontEnd/cart.jsp").forward(request, response);
    }
}
