<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/frontEnd/common/header.jsp" />
<div class="card" style="max-width: 520px; margin: 0 auto;">
    <h1>會員登入</h1>
    <% if (request.getParameter("registered") != null) { %>
        <div class="success">註冊成功，請登入。</div>
    <% } %>
    <% if (request.getAttribute("error") != null) { %>
        <div class="error"><%=request.getAttribute("error")%></div>
    <% } %>
    <form action="<%=request.getContextPath()%>/login" method="post">
        <label>帳號</label>
        <input type="text" name="username" required>
        <label>密碼</label>
        <input type="password" name="password" required>
        <button type="submit">登入</button>
        <a class="btn btn-secondary" href="<%=request.getContextPath()%>/register">註冊</a>
    </form>
    <p>測試帳號：admin / 1234</p>
</div>
<jsp:include page="/frontEnd/common/footer.jsp" />
