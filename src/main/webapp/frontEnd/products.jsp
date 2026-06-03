<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,backEnd.entity.Product" %>
<jsp:include page="/frontEnd/common/header.jsp" />
<h1>商品列表</h1>
<p>選擇商品加入購物車。</p>
<div class="grid">
    <%
        List<Product> productList = (List<Product>) request.getAttribute("productList");
        if (productList != null) {
            for (Product product : productList) {
    %>
    <div class="card product-card">
        <h3><%=product.getName()%></h3>
        <p><%=product.getDescription()%></p>
        <p class="price">NT$ <%=product.getPrice()%></p>
        <p>庫存：<%=product.getStock()%></p>
        <form action="<%=request.getContextPath()%>/cart/add" method="post">
            <input type="hidden" name="productId" value="<%=product.getId()%>">
            <label>數量</label>
            <input type="number" name="quantity" value="1" min="1" max="<%=product.getStock()%>">
            <button type="submit">加入購物車</button>
        </form>
    </div>
    <%
            }
        }
    %>
</div>
<jsp:include page="/frontEnd/common/footer.jsp" />
