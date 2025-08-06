<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userDetail.css" />
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/userDetail.js"></script>
<title>회원관리</title>
<script type="text/javascript">
    function confirmDelete() {
        if (confirm("정말 탈퇴하시겠습니까?")) {
           alert("탈퇴가 완료되었습니다!");
            location.href = "${pageContext.request.contextPath}/user/deleteOk.do?user_code=${sessionScope.loginUser.user_code}";
        }else {
           return false;
        }
    }
</script>
</head>
<body>
<%@ include file="../header.jsp" %>
<div class="container">
   <h1>마이페이지</h1>
   <hr>
   <div style="display: flex; align-items: center; justify-content: space-between; width: 100%;">
     <h3 style="margin: 0;">회원정보</h3>
     <a href="${contextPath}/user/update.do">
       <input type="button" value="수정하기">
     </a>
   </div>
   <table>
   <tr>
      <td>회원번호</td>
      <td>${sessionScope.loginUser.user_code}</td>
   </tr>
   <tr>
      <td>아이디</td>
      <td>${sessionScope.loginUser.user_id}</td>
   </tr>
   <tr>
      <td>이름</td>
      <td>${sessionScope.loginUser.user_name}</td>
   </tr>
   <tr>
      <td>별명</td>
      <td>${sessionScope.loginUser.user_name2}</td>
   </tr>
   <tr>
      <td>이메일</td>
      <td>${sessionScope.loginUser.email}</td>
   </tr>
   <tr>
      <td>휴대폰번호</td>
      <td>${sessionScope.loginUser.phone}</td>
   </tr>
   <tr>
      <td>가입일시</td>
      <td>${sessionScope.loginUser.reg_date}</td>
   </tr>
   
   
   
   </table>
   <a href="${contextPath}/user/productLike.do"><h3>찜 목록</h3></a>
   <c:choose>
       <c:when test="${not empty wishList}">
           <table border="1">
               <tr>
                   <th>상품명</th>
                   <th>가격</th>
               </tr>
               <c:forEach var="product" items="${wishList}" varStatus="status">
             <tr class="product ${status.index >= 4 ? 'hidden-wishList' : ''}">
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
<div class="more-btn-wrapper">
  <button id="loadMoreW" class="btn-detail-search">더보기</button>
</div>

   <br><br>
    <div style="display: flex; align-items: center; justify-content: space-between; width: 100%;">
     <h3 style="margin: 0;">내 판매 상품 목록</h3>
     <a href="${contextPath}/deal/dealList.do?user_code=${sessionScope.loginUser.user_code}">
       <input type="button" value="거래내역">
     </a>
   </div>
   
	<c:choose>
	    <c:when test="${not empty sellingList}">
	        <table border="1">
	            <tr>
	                <th>상품명</th>
	                <th>가격</th>
	            </tr>
	            <c:forEach var="product" items="${sellingList}" varStatus="status">
	                <tr class="product ${status.index >= 4 ? 'hidden-product' : ''}">
	                    <td>
	                        <a href="${contextPath}/product/detail.do?product_code=${product.product_code}">
	                            <c:out value="${product.product_name}" />
	                        </a>
	                    </td>
	                    <td>
	                        <c:out value="${product.price}" />원
	                    </td>
	                </tr>
	            </c:forEach>
	        </table>
	    </c:when>
	    <c:otherwise>
	        <p>판매한 상품이 없습니다.</p>
	    </c:otherwise>
	</c:choose>
<div class="more-btn-wrapper">
  <button id="loadMoreBtn" class="btn-detail-search">더보기</button>
</div>

   <br><br>
   
   <input type="button" value="회원탈퇴" onclick="confirmDelete()">
</div>
<%@ include file="../footer.jsp" %>
</body>
</html>