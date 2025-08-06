<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>리뷰 등록</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/review.css" />

</head>
<body>
<%@ include file="../header.jsp" %>
<form action="${contextPath}/review/reviewInsertOk.do" enctype="multipart/form-data" method="post">
<input type="hidden" name="deal_code" value="${deal.deal_code}">
<input type="hidden" name="seller_code" value="${deal.seller_code}">
<input type="hidden" name="seller_name2" value="${deal.seller_name2}">
<input type="hidden" name="product_code" value="${deal.product_code}">
<table>

<tr>
	<td>평점</td>
	<td><input type="number" name="rating" min="0" max="5"></td>
</tr>	
<tr>
	<td>리뷰 내용</td>
	<td colspan="2"><textarea rows="10" cols="50" name="content"></textarea></td>
</tr>
<tr>
	<td></td>
	<td><input type="file" name="review_img"></td>
</tr>
<tr>
	<td><input type="submit" value="입력">
	<input type="reset" value="취소"></td>
	
</tr>

</table>
</form>
<%@ include file="../footer.jsp" %>
</body>
</html>