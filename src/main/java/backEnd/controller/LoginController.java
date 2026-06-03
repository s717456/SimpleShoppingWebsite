package backEnd.controller;

import java.io.IOException;

import backEnd.dao.impl.MemberDaoImpl;
import backEnd.entity.Member;
import backEnd.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/frontEnd/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Member member = new MemberDaoImpl().login(username, PasswordUtil.sha256(password));
            if (member != null) {
                request.getSession().setAttribute("M", member);
                response.sendRedirect(request.getContextPath() + "/products");
            } else {
                request.setAttribute("error", "帳號或密碼錯誤");
                request.getRequestDispatcher("/frontEnd/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
