<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/productUpdate.css" />
<script src="${pageContext.request.contextPath}/resources/js/productUpdate.js"></script>
<meta charset="UTF-8">
<title>거래 상태 변경</title>
<script>
// 거래상태가 '나눔'일 때 가격 필드 숨기기
function PriceField() {
    var status = document.querySelector('select[name="status"]').value;
    var priceRow = document.getElementById('priceRow');
    var priceInput = document.querySelector('input[name="price"]');
    if (status === '나눔') {
        priceRow.style.display = 'none';
        priceInput.required = false;
        priceInput.value = 0; // 값 초기화
    } else {
        priceRow.style.display = '';
        priceInput.required = true;
    }
}

//판매완료 처리
function finishStatus() {
    var status = document.querySelector('select[name="status"]').value;
    if (status === '판매완료') {
        if (confirm("판매완료로 설정하겠습니까?\n판매완료로 수정완료 시 수정이 불가합니다.")) {
            var finishClear = document.querySelectorAll('tr.finish');
            finishClear.forEach(tr => tr.style.display = 'none');
        }else {
        	status.value="";
        	PriceField();
        }
    } else {
    	var finishRows = document.querySelectorAll('tr.finish');
        finishRows.forEach(tr => tr.style.display = '');
        PriceField();
    }
}

document.addEventListener('DOMContentLoaded', function() {
    PriceField();
    finishStatus();
    var statusSelect = document.querySelector('select[name="status"]');
    statusSelect.addEventListener('change', function() {
        PriceField();
        finishStatus();
    });
});
</script>
</head>
<body>
<%@ include file="../header.jsp" %>

<div class="container">
	<h1>상품 상태 변경</h1>
	<hr>
	<form action="${contextPath}/product/updateOk.do" method="post" enctype="multipart/form-data">
		<input type="hidden" name="product_code" value="${productdto.product_code}" />
		<input type="hidden" name="oldImg" value="${productdto.product_img}">
		<table border="1" cellpadding="10" >
        <tr>
            <td><b>상품명</b></td>
            <td><input type="text" name="product_name" value="${productdto.product_name}" required></td>
        </tr>
        <tr class="finish">
            <td><b>상품 이미지</b></td>
            <td><input type="file" name="product_img" value="${productdto.product_img}"></td>
            <td rowspan="8" style="width:220px; text-align:center;">
                    <c:choose>
                        <c:when test="${not empty productdto.product_img}">
                            <img src="${pageContext.request.contextPath}/img/product/${productdto.product_img}"/>
                        </c:when>
                        <c:otherwise>
                            <img src="${pageContext.request.contextPath}/img/placeholder.png" alt="이미지 없음" />
                        </c:otherwise>
                    </c:choose>
                </td>
        </tr>
        <tr class="finish">
        	<td><b>카테고리</b></td>
            <td>        
	            <select name="category" required>
		            <option value="" ${empty productdto.category ? 'selected' : '' }>-- 선택 --</option>
		            <option value="디지털기기" ${productdto.category == '디지털기기' ? 'selected' : ''}>디지털기기</option>
				    <option value="생활가전" ${productdto.category == '생활가전' ? 'selected' : ''}>생활가전</option>
				    <option value="가구/인테리어" ${productdto.category == '가구/인테리어' ? 'selected' : ''}>가구/인테리어</option>
				    <option value="생활/주방" ${productdto.category == '생활/주방' ? 'selected' : ''}>생활/주방</option>
				    <option value="유아동" ${productdto.category == '유아동' ? 'selected' : ''}>유아동</option>
				    <option value="유아도서" ${productdto.category == '유아도서' ? 'selected' : ''}>유아도서</option>
				    <option value="여성의류" ${productdto.category == '여성의류' ? 'selected' : ''}>여성의류</option>
				    <option value="여성잡화" ${productdto.category == '여성잡화' ? 'selected' : ''}>여성잡화</option>
				    <option value="남성패션/잡화" ${productdto.category == '남성패션/잡화' ? 'selected' : ''}>남성패션/잡화</option>
				    <option value="뷰티/미용" ${productdto.category == '뷰티/미용' ? 'selected' : ''}>뷰티/미용</option>
				    <option value="스포츠/레저" ${productdto.category == '스포츠/레저' ? 'selected' : ''}>스포츠/레저</option>
				    <option value="취미/게임/음반" ${productdto.category == '취미/게임/음반' ? 'selected' : ''}>취미/게임/음반</option>
				    <option value="도서" ${productdto.category == '도서' ? 'selected' : ''}>도서</option>
				    <option value="티켓/교환권" ${productdto.category == '티켓/교환권' ? 'selected' : ''}>티켓/교환권</option>
				    <option value="가공식품" ${productdto.category == '가공식품' ? 'selected' : ''}>가공식품</option>
				    <option value="건강기능식품" ${productdto.category == '건강기능식품' ? 'selected' : ''}>건강기능식품</option>
				    <option value="반려동물용품" ${productdto.category == '반려동물용품' ? 'selected' : ''}>반려동물용품</option>
				    <option value="식물" ${productdto.category == '식물' ? 'selected' : ''}>식물</option>
				    <option value="기타 중고물품" ${productdto.category == '기타 중고물품' ? 'selected' : ''}>기타 중고물품</option>
				</select>
        	</td>
        </tr>
        <tr id="priceRow" class="finish">
            <td><b>가격</b></td>
            <td><input type="number" name="price" min="0" value="0" required></td>
        </tr>
        <tr class="finish">
            <td><b>상품 설명</b></td>
            <td><textarea name="description" rows="5" cols="40">${productdto.description}</textarea></td>
        </tr>
        <tr>
      		<td><b>거래상태</b></td>
            <td>        
	            <select name="status" required>
	            	<option value="판매중" ${productdto.status == '판매중' ? 'selected' : ''}>판매중</option>
	            	<option value="나눔" ${productdto.status == '나눔' ? 'selected' : ''}>나눔</option>
	            	<option value="예약중" ${productdto.status == '예약중' ? 'selected' : ''}>예약중</option>
	            	<option value="판매완료" ${productdto.status == '판매완료' ? 'selected' : ''}>판매완료</option>
        		</select>
        	</td>
        </tr>
        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="수정완료">
        		<a href="${pageContext.request.contextPath}/product/detail.do?product_code=${productdto.product_code}">
                <input type="button" value="목록으로"></a>
            </td>
        </tr>
    </table>
</form> 
</div>
<%@ include file="../footer.jsp" %>
</body>
</html>