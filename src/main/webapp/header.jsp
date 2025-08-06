<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String contextPath = request.getContextPath();
    pageContext.setAttribute("contextPath", contextPath);
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>Header - 호박고구마켓</title>
    <link rel="stylesheet" href="${contextPath}/resources/css/header.css" />
</head>
<body>
<header>
    <div class="header-logo">
        <a href="${contextPath}/main.jsp" style="display: flex; align-items: center;">
            <img src="${contextPath}/img/logo/spologo.jpg" alt="로고" style="height: 30px; margin-right: 10px;">
            <span>호박고구마켓</span>
        </a>
    </div>
    <nav>
        <ul>
            <c:choose>
                <c:when test="${empty sessionScope.loginUser.user_code}">
                    <li><a href="${contextPath}/user/login.do">로그인/회원가입</a></li>
                </c:when>
                <c:otherwise>
                    <li class="header_user_name2">${sessionScope.loginUser.user_name2}님</li>
                    <li><a href="${contextPath}/user/logout.do">로그아웃</a></li>
                    <li><a href="${contextPath}/user/detail.do">마이페이지</a></li>
                </c:otherwise>
            </c:choose>

            <li class="product-menu">
                <a href="${contextPath}/product/productList.do">상품</a>
                <div class="submenu">
                    <a href="${contextPath}/product/productList.do">상품목록</a>  
                    <c:choose>
                        <c:when test="${empty sessionScope.loginUser.user_code}">
                            <input type="button" value="상품등록" 
                                   onclick="alert('로그인이 필요합니다.'); location.href='${contextPath}/user/login.do';" />
                        </c:when>
                        <c:otherwise>
                            <form action="${contextPath}/product/productInsert.do" method="post" style="margin:0; display:inline;">
                                <button type="submit">상품등록</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </li>
        </ul>
    </nav>
</header>
</body>
</html>
