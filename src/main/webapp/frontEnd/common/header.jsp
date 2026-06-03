<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="backEnd.entity.Member" %>
<%
    String ctx = request.getContextPath();
    Member loginMember = (Member) session.getAttribute("M");
%>
<!DOCTYPE html>
<html lang="zh-Hant">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Simple Shopping Website</title>
    <link rel="stylesheet" href="<%=ctx%>/assets/style.css">
</head>
<body>
<div class="navbar">
    <div class="brand"><a href="<%=ctx%>/products">Simple Shop</a></div>
    <div>
        <a href="<%=ctx%>/products">商品列表</a>
        <a href="<%=ctx%>/cart">購物車</a>
        <% if (loginMember != null) { %>
            <a href="<%=ctx%>/member/list">會員管理</a>
            <span>您好，<%=loginMember.getName()%></span>
            <a href="<%=ctx%>/logout">登出</a>
        <% } else { %>
            <a href="<%=ctx%>/login">登入</a>
            <a href="<%=ctx%>/register">註冊</a>
        <% } %>
    </div>
</div>
<div class="container">
