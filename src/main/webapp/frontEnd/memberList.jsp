<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,backEnd.entity.Member" %>
<jsp:include page="/frontEnd/common/header.jsp" />
<h1>會員管理</h1>
<p><a class="btn" href="<%=request.getContextPath()%>/member/create">新增會員</a></p>
<table>
    <tr>
        <th>ID</th>
        <th>姓名</th>
        <th>帳號</th>
        <th>地址</th>
        <th>電話</th>
        <th>操作</th>
    </tr>
    <%
        List<Member> memberList = (List<Member>) request.getAttribute("memberList");
        if (memberList != null) {
            for (Member member : memberList) {
    %>
    <tr>
        <td><%=member.getId()%></td>
        <td><%=member.getName()%></td>
        <td><%=member.getUsername()%></td>
        <td><%=member.getAddress() == null ? "" : member.getAddress()%></td>
        <td><%=member.getPhone() == null ? "" : member.getPhone()%></td>
        <td>
            <a class="btn btn-secondary" href="<%=request.getContextPath()%>/member/update?id=<%=member.getId()%>">修改</a>
            <form class="inline-form" action="<%=request.getContextPath()%>/member/delete" method="post" onsubmit="return confirm('確定要刪除這位會員嗎？');">
                <input type="hidden" name="id" value="<%=member.getId()%>">
                <button class="btn-danger" type="submit">刪除</button>
            </form>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
<jsp:include page="/frontEnd/common/footer.jsp" />
