<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>거래 내역</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/dealList.css" />
</head>

<body>

<%@ include file="../header.jsp" %>

<div class="container">
  <h2 class="deal-title">나의 거래 내역</h2>

  <c:choose>
    <c:when test="${empty dealList && empty sellList}">
      <p class="empty-message">거래 내역이 없습니다.</p>
    </c:when>
    <c:otherwise>
      <table class="deal-table">
        <thead>
          <tr>
            <th>구분</th>
            <th>거래번호</th>
            <th>상품코드</th>
            <th>판매자</th>
            <th>구매자</th>
            <th>거래방법</th>
            <th>거래일자</th>
            <th>리뷰</th>
          </tr>
        </thead>
        <tbody>
          <!-- 구매 내역 -->
          <c:forEach var="deal" items="${dealList}">
            <tr>
              <td>구매</td>
              <td>${deal.deal_code}</td>
              <td>
                <a href="${contextPath}/product/detail.do?product_code=${deal.product_code}">
                  ${deal.product_code}
                </a>
              </td>
              <td>${deal.seller_name2}</td>
              <td>${deal.buyer_name2}</td>
              <td>${deal.method}</td>
              <td>
                <fmt:formatDate value="${deal.deal_date}" pattern="yyyy-MM-dd" />
              </td>
              <td>
                <c:choose>
                  <c:when test="${deal.reviewExists}">
                    <a href="${contextPath}/review/reviewUpdate.do?deal_code=${deal.deal_code}">수정</a> /
                    <a href="${contextPath}/review/reviewDelete.do?deal_code=${deal.deal_code}"
   												onclick="return confirm('정말 삭제하시겠습니까?');">삭제</a>
                  </c:when>
                  <c:otherwise>
                    <a href="${contextPath}/review/reviewInsert.do?deal_code=${deal.deal_code}">리뷰하기</a>
                  </c:otherwise>
                </c:choose>
              </td>
            </tr>
          </c:forEach>

          <!-- 판매 내역 -->
          <c:forEach var="sell" items="${sellList}">
            <tr>
              <td>판매</td>
              <td>${sell.deal_code}</td>
              <td>
                <a href="${contextPath}/product/detail.do?product_code=${sell.product_code}">
                  ${sell.product_code}
                </a>
              </td>
              <td>${sell.seller_name2}</td>
              <td>${sell.buyer_name2}</td>
              <td>${sell.method}</td>
              <td>
                <fmt:formatDate value="${sell.deal_date}" pattern="yyyy-MM-dd" />
              </td>
              <td>-</td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:otherwise>
  </c:choose>
</div>

<%@ include file="../footer.jsp" %>
</body>
</html>
