<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="/frontEnd/common/header.jsp" />
<div class="card">
    <h1>結帳完成</h1>
    <p>本次消費金額：NT$ <%=request.getAttribute("total")%></p>
    <p>這是教學範例：購物車已清空，尚未把訂單寫入資料庫。</p>
    <a class="btn" href="<%=request.getContextPath()%>/products">回商品列表</a>
</div>
<jsp:include page="/frontEnd/common/footer.jsp" />
