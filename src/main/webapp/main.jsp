<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>호박고구마마켓</title>
<script>
    const contextPath = '${pageContext.request.contextPath}';
</script>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/main.css" />
<script src="${pageContext.request.contextPath}/resources/js/main.js"></script>
    
</head>
<body>
<%@ include file="/header.jsp" %>
    <div>
        <img id="logo" src="/mainproject/img/logo/spologo.jpg" alt="호박고구마 로고" onclick="goToProductList()">
    </div>
    <div>
        <p style="color: gray; font-size: 14px;">로고를 클릭하면 상품목록으로 이동됩니다.</p><br><br>
    </div>
    <div id="welcome-box">
        어서오세요. 호박고구마 마켓입니다.
    </div>
    
<%@ include file="/footer.jsp" %>
</body>
</html>