<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/dealPage.css" />
<script src="${pageContext.request.contextPath}/resources/js/dealPage.js"></script>
    <meta charset="UTF-8">
    <title>거래 페이지</title>
    <script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
    <script>
        function execDaumPostcode() {
            new daum.Postcode({
                oncomplete: function(data) {
                    document.getElementById('zipcode').value = data.zonecode;
                    document.getElementById('address').value = data.address;
                }
            }).open();
        }

        function toggleTradeMethod() {
            const method = document.querySelector('input[name="method"]:checked').value;
            const shippingDiv = document.getElementById('shipping-address');
            const meetDiv = document.getElementById('direct-trade');

            if (method === '택배') {
                shippingDiv.style.display = 'block';
                meetDiv.style.display = 'none';
            } else if (method === '직거래') {
                shippingDiv.style.display = 'none';
                meetDiv.style.display = 'block';
            }
        }
    </script>
    <style>
        .form-group {
            margin-bottom: 10px;
        }
        #shipping-address, #direct-trade {
            display: none;
        }
    </style>
</head>
<body>
<%@ include file="../header.jsp" %>
<h2>거래 정보 입력</h2>

<form action="${contextPath}/dealInsert.do" method="post">
    
    <!-- 거래 방식 선택 -->
    <div class="form-group">
        <label>거래 방식:</label><br>
        <label><input type="radio" name="method" value="택배" onclick="toggleTradeMethod()"> 택배</label>
        <label><input type="radio" name="method" value="직거래" onclick="toggleTradeMethod()"> 직거래</label>
    </div>

    <!-- 택배용 주소 입력 -->
    <div id="shipping-address">
        <div class="form-group">
            <label>주소:</label><br>
            <input type="text" id="zipcode" name="zipcode" placeholder="우편번호" readonly>
            <button type="button" onclick="execDaumPostcode()">우편번호 검색</button><br>
            <input type="text" id="address" name="address" placeholder="주소" style="width: 300px;" readonly>
        </div>
    </div>

    <!-- 직거래용 위치 + 시간 -->
    <div id="direct-trade">
        <div class="form-group">
            <label>만나는 위치:</label><br>
            <input type="text" name="meet_location" placeholder="예: 강남역 1번 출구 앞 스타벅스" style="width: 300px;">
        </div>
        <div class="form-group">
            <label>만나는 시간:</label><br>
            <input type="datetime-local" name="meet_time">
        </div>
    </div>

    <!-- 제출 -->
    <button type="submit">거래 등록</button>
	<button type="button" onclick="location.href='${contextPath}/productDetail.do?product_code=${productdto.product_code}'">
    거래 취소
</button>
</form>

<%@ include file="../footer.jsp" %>
</body>
</html>
