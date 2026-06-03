package backEnd.controller;

import java.io.IOException;

import backEnd.dao.impl.MemberDaoImpl;
import backEnd.entity.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/member/delete")
public class MemberDeleteController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("M") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Member loginMember = (Member) request.getSession().getAttribute("M");
            new MemberDaoImpl().deleteMember(id);
            if (loginMember != null && loginMember.getId() == id) {
                request.getSession().invalidate();
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/member/list");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
