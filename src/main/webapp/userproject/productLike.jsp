<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userDetail.css" />
<script src="${pageContext.request.contextPath}/resources/js/userDetail.js"></script>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ include file="../header.jsp" %>

   <c:choose>
       <c:when test="${not empty wishList}">
           <table border="1">
               <tr>
                   <th>상품명</th>
                   <th>가격</th>
               </tr>
               <c:forEach var="product" items="${wishList}">
             <tr>
                 <td>
                     <a href="${contextPath}/product/detail.do?product_code=${product.product_code}">
                         <c:out value="${product.product_name}" />
                     </a>
                 </td>
                 <td><c:out value="${product.price}" />원</td>
             </tr>
            </c:forEach>
           </table>
       </c:when>
       <c:otherwise>
           <p>찜한 상품이 없습니다.</p>
       </c:otherwise>
   </c:choose>
<%@ include file="../footer.jsp" %>
</body>
</html>