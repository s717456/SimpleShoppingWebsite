<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/frontEnd/common/header.jsp" />
<div class="card" style="max-width: 620px; margin: 0 auto;">
    <h1>會員註冊</h1>
    <% if (request.getAttribute("error") != null) { %>
        <div class="error"><%=request.getAttribute("error")%></div>
    <% } %>
    <form action="<%=request.getContextPath()%>/register" method="post">
        <label>姓名</label>
        <input type="text" name="name" required>
        <label>帳號</label>
        <input type="text" name="username" required>
        <label>密碼</label>
        <input type="password" name="password" required>
        <label>地址</label>
        <input type="text" name="address">
        <label>電話</label>
        <input type="text" name="phone">
        <button type="submit">送出註冊</button>
    </form>
</div>
<jsp:include page="/frontEnd/common/footer.jsp" />
