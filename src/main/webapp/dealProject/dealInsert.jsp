<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>거래 페이지</title>

    <!-- CSS, JS 외부 링크 -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/dealInsert.css" />
    <script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
    <script src="${pageContext.request.contextPath}/resources/js/dealInsert.js"></script>
</head>
<body>
<%@ include file="../header.jsp" %>

<h2>거래 정보 입력</h2>

<form action="${contextPath}/deal/dealInsertOk.do" method="post" onsubmit="return validateForm();">
    <input type="hidden" name="product_code" value="${dto.product_code}">
    <input type="hidden" name="seller_code" value="${dto.seller_code}">
    <input type="hidden" name="seller_name2" value="${dto.seller_name2}">
    <input type="hidden" name="buyer_code" value="${sessionScope.loginUser.user_code}">
    <input type="hidden" name="buyer_name2" value="${sessionScope.loginUser.user_name2}">

    <p>${dto.product_name}</p>
    <img src="${pageContext.request.contextPath}/img/product/${dto.product_img}" alt="상품 이미지" />

    <!-- 거래 방식 선택 (기본 선택 없음) -->
    <div class="form-group">
        <label>거래 방식:</label><br>
        <label><input type="radio" name="method" value="택배" onclick="toggleTradeMethod()"> 택배</label>
        <label><input type="radio" name="method" value="직거래" onclick="toggleTradeMethod()"> 직거래</label>
    </div>

    <!-- 택배 주소 입력 -->
    <div id="shipping-address">
        <div class="form-group">
            <label>주소:</label><br>
            <button type="button" onclick="execDaumPostcode()">우편번호 검색</button><br>
            <input type="text" id="zipcode" name="zipcode" placeholder="우편번호" readonly><br>
            <input type="text" id="address" name="address" placeholder="주소" readonly>
        </div>
    </div>

    <!-- 직거래 장소 및 시간 -->
    <div id="direct-trade">
        <div class="form-group">
            <label>만나는 위치:</label><br>
            <input type="text" name="meet_location" placeholder="예: 강남역 1번 출구 앞 스타벅스">
        </div>
        <div class="form-group">
            <label>만나는 시간:</label><br>
            <input type="datetime-local" name="meet_time">
        </div>
    </div>

  
    <input type="submit" value="거래 등록" class="trade-button">
     <button type="button" class="trade-button"
            onclick="location.href='${pageContext.request.contextPath}/deal/dealFalse.do'">거래 취소</button>
</form>

<%@ include file="../footer.jsp" %>
</body>
</html>
