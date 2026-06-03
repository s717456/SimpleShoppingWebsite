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

@WebServlet("/member/create")
public class MemberCreateController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.getRequestDispatcher("/frontEnd/memberForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String name = request.getParameter("name");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");

        try {
            MemberDaoImpl dao = new MemberDaoImpl();
            if (dao.checkUsername(username)) {
                request.setAttribute("error", "帳號已存在");
                request.getRequestDispatcher("/frontEnd/memberForm.jsp").forward(request, response);
                return;
            }
            dao.addMember(new Member(name, username, PasswordUtil.sha256(password), address, phone));
            response.sendRedirect(request.getContextPath() + "/member/list");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
