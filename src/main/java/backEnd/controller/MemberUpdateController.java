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

@WebServlet("/member/update")
public class MemberUpdateController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Member member = new MemberDaoImpl().findById(id);
            request.setAttribute("member", member);
            request.getRequestDispatcher("/frontEnd/memberForm.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String address = request.getParameter("address");
            String phone = request.getParameter("phone");

            MemberDaoImpl dao = new MemberDaoImpl();
            Member old = dao.findById(id);
            if (old == null) {
                response.sendRedirect(request.getContextPath() + "/member/list");
                return;
            }
            if (dao.checkUsernameExceptId(username, id)) {
                request.setAttribute("error", "帳號已被其他會員使用");
                request.setAttribute("member", old);
                request.getRequestDispatcher("/frontEnd/memberForm.jsp").forward(request, response);
                return;
            }

            String finalPassword = (password == null || password.isBlank())
                ? old.getPassword()
                : PasswordUtil.sha256(password);

            Member member = new Member(id, name, username, finalPassword, address, phone);
            dao.updateMember(member);

            Member loginMember = (Member) request.getSession().getAttribute("M");
            if (loginMember != null && loginMember.getId() == id) {
                request.getSession().setAttribute("M", dao.findById(id));
            }

            response.sendRedirect(request.getContextPath() + "/member/list");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
