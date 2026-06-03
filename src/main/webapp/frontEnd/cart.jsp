<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,backEnd.entity.CartItem" %>
<jsp:include page="/frontEnd/common/header.jsp" />
<h1>購物車</h1>
<%
    Map<Integer, CartItem> cart = (Map<Integer, CartItem>) request.getAttribute("cart");
    Integer total = (Integer) request.getAttribute("total");
    if (cart == null || cart.isEmpty()) {
%>
    <div class="card">
        <p>購物車目前是空的。</p>
        <a class="btn" href="<%=request.getContextPath()%>/products">回商品列表</a>
    </div>
<%
    } else {
%>
<table>
    <tr>
        <th>商品</th>
        <th>單價</th>
        <th>數量</th>
        <th>小計</th>
        <th>操作</th>
    </tr>
    <% for (CartItem item : cart.values()) { %>
    <tr>
        <td><%=item.getProduct().getName()%></td>
        <td>NT$ <%=item.getProduct().getPrice()%></td>
        <td>
            <form class="inline-form" action="<%=request.getContextPath()%>/cart/update" method="post">
                <input type="hidden" name="productId" value="<%=item.getProduct().getId()%>">
                <input class="qty-input" type="number" name="quantity" min="0" value="<%=item.getQuantity()%>">
                <button type="submit">更新</button>
            </form>
        </td>
        <td>NT$ <%=item.getSubTotal()%></td>
        <td>
            <form class="inline-form" action="<%=request.getContextPath()%>/cart/remove" method="post">
                <input type="hidden" name="productId" value="<%=item.getProduct().getId()%>">
                <button class="btn-danger" type="submit">移除</button>
            </form>
        </td>
    </tr>
    <% } %>
</table>
<div class="card">
    <h2>總金額：NT$ <%=total%></h2>
    <form action="<%=request.getContextPath()%>/checkout" method="post">
        <button type="submit">結帳</button>
        <a class="btn btn-secondary" href="<%=request.getContextPath()%>/products">繼續購物</a>
    </form>
    <p>提醒：此範例結帳只示範清空購物車，尚未建立訂單資料表。</p>
</div>
<% } %>
<jsp:include page="/frontEnd/common/footer.jsp" />
