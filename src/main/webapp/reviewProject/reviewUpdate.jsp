<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/review.css" />

<title>리뷰 수정</title>
</head>
<body>
<%@ include file="../header.jsp" %>
<form action="${contextPath}/review/reviewUpdateOk.do" enctype="multipart/form-data" method="post">
<input type="hidden" name="deal_code" value="${dto.deal_code}">
<input type="hidden" name="oldImg" value="${dto.review_img}">
<table>
<tr>
	<td>평점</td>
	<td><input type="number" name="rating" value="${dto.rating}"></td>
	<td rowspan="2">
	<c:if test="${not empty dto.review_img}">
       <img src="../img/review/${dto.review_img}" width="100"/>
    </c:if>
	<input type="file" name="review_img">
	</td>
</tr>	
<tr>
	<td colspan="2"><textarea rows="10" cols="50" name="content">${dto.content}</textarea></td>
</tr>
<tr>
	<td><input type="submit" value="수정" onclick="return confirm('수정하시겠습니까?');">
	<input type="reset" value="취소"></td>
</tr>
</table>
</form>
<%@ include file="../footer.jsp" %>
</body>
</html>