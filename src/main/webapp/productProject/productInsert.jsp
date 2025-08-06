<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<script>
    const contextPath = '${pageContext.request.contextPath}';
</script>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/productInsert.css" />
<script src="${pageContext.request.contextPath}/resources/js/productInsert.js"></script>
<meta charset="UTF-8">
<title>productInsert.jsp</title>
</head>
<body>
<%@ include file="../header.jsp" %>

<form action="${contextPath}/product/productInsertOk.do"
      method="post" enctype="multipart/form-data">
<input type="hidden" name="seller_code" value="${sessionScope.loginUser.user_code}">      

    <table class="product-table">
    	<tr>
            <td><b>판매자</b></td>
            <td><input type="text" name="seller_name2" value="${sessionScope.loginUser.user_name2 }" readonly></td>
        </tr>
        <tr>
            <td><b>상품명 *</b></td>
            <td><input type="text" name="product_name" required></td>
        </tr>
        <tr>
            <td><b>상품 이미지</b></td>
            <td><input type="file" name="product_img"></td>
        </tr>
        <tr>
      		<td><b>거래상태</b></td>
            <td>        
	            <select name="status" required>
	            	<option value="판매중">판매중</option>
	            	<option value="나눔">나눔</option>
        		</select>
        	</td>
        </tr>
        <tr id="priceRow">
            <td><b>가격 *</b></td>
            <td><input type="number" name="price" min="0" value="0" required></td>
        </tr>
        <tr>
            <td><b>지역</b></td>
            <td>
				<select name="region" id="region" required>
				    <option value="">-- 선택 --</option>
				    <option value="서울특별시">서울특별시</option>
				    <option value="인천광역시">인천광역시</option>
				    <option value="대전광역시">대전광역시</option>
				    <option value="대구광역시">대구광역시</option>
				    <option value="부산광역시">부산광역시</option>
				    <option value="광주광역시">광주광역시</option>
				    <option value="울산광역시">울산광역시</option>
				    <option value="경기도">경기도</option>
				    <option value="강원도">강원도</option>
				    <option value="충청도">충청도</option>
				    <option value="전라도">전라도</option>
				    <option value="경상도">경상도</option>
				    <option value="제주도">제주도</option>
				</select>
            </td>
        </tr>
        <tr>
            <td><b>상품 설명</b></td>
            <td><textarea name="description" rows="5" cols="40"></textarea></td>
        </tr>
        <tr>
            <td><b>관련 URL *</b></td>
            <td><input type="url" name="url" placeholder="https://example.com" required></td>
        </tr>
        <tr>
            <td><b>카테고리</b></td>
            <td>        
	            <select name="category" required>
		            <option value="">-- 선택 --</option>
		            <option value="디지털기기">디지털기기</option>
		            <option value="생활가전">생활가전</option>
		            <option value="가구/인테리어">가구/인테리어</option>
		            <option value="생활/주방">생활/주방</option>
		            <option value="유아동">유아동</option>
		            <option value="유아도서">유아도서</option>
		            <option value="여성의류">여성의류</option>
		            <option value="여성잡화">여성잡화</option>
		            <option value="남성패션/잡화">남성패션/잡화</option>
		            <option value="뷰티/미용">뷰티/미용</option>
		            <option value="스포츠/레저">스포츠/레저</option>
		            <option value="취미/게임/음반">취미/게임/음반</option>
		            <option value="도서">도서</option>
		            <option value="티켓/교환권">티켓/교환권</option>
		            <option value="가공식품">가공식품</option>
		            <option value="건강기능식품">건강기능식품</option>
		            <option value="반려동물용품">반려동물용품</option>
		            <option value="식물">식물</option>
		            <option value="기타 중고물품">기타 중고물품</option>
	        	</select>
        	</td>
        </tr>
        <tr>
            <td colspan="2">
                <div class="form-buttons">
                    <input type="submit" value="제품 등록">
                    <input type="reset" value="다시 작성">
                    <a href="${contextPath}/product/productList.do"><button type="button">취소</button></a>
                </div>
            </td>
        </tr>
    </table>
</form>

<%@ include file="../footer.jsp" %>
</body>
</html>
