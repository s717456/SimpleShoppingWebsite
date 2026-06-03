<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="backEnd.entity.Member" %>
<%
    Member member = (Member) request.getAttribute("member");
    boolean edit = member != null;
    String action = edit ? request.getContextPath() + "/member/update" : request.getContextPath() + "/member/create";
%>
<jsp:include page="/frontEnd/common/header.jsp" />
<div class="card" style="max-width: 620px; margin: 0 auto;">
    <h1><%=edit ? "修改會員" : "新增會員"%></h1>
    <% if (request.getAttribute("error") != null) { %>
        <div class="error"><%=request.getAttribute("error")%></div>
    <% } %>
    <form action="<%=action%>" method="post">
        <% if (edit) { %>
            <input type="hidden" name="id" value="<%=member.getId()%>">
        <% } %>
        <label>姓名</label>
        <input type="text" name="name" required value="<%=edit ? member.getName() : ""%>">
        <label>帳號</label>
        <input type="text" name="username" required value="<%=edit ? member.getUsername() : ""%>">
        <label>密碼 <%=edit ? "（不修改請留空）" : ""%></label>
        <input type="password" name="password" <%=edit ? "" : "required"%>>
        <label>地址</label>
        <input type="text" name="address" value="<%=edit && member.getAddress() != null ? member.getAddress() : ""%>">
        <label>電話</label>
        <input type="text" name="phone" value="<%=edit && member.getPhone() != null ? member.getPhone() : ""%>">
        <button type="submit">儲存</button>
        <a class="btn btn-secondary" href="<%=request.getContextPath()%>/member/list">返回</a>
    </form>
</div>
<jsp:include page="/frontEnd/common/footer.jsp" />
