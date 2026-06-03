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

@WebServlet("/checkout")
public class CheckoutController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        Map<Integer, CartItem> cart = CartUtil.getCart(request.getSession());
        int total = CartUtil.getTotal(cart);
        cart.clear();
        request.setAttribute("total", total);
        request.getRequestDispatcher("/frontEnd/checkoutSuccess.jsp").forward(request, response);
    }
}
