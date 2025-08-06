<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>${productdto.product_name} 상세 정보</title>
    <link rel="stylesheet" href="${contextPath}/resources/css/productDetail.css" />
    <script src="${contextPath}/resources/js/productDetail.js" defer></script>
</head>
<body>
<%@ include file="../header.jsp" %>

<div class="container">
    <table>
        <tr>
            <td>제품명</td>
            <td>${productdto.product_name}</td>
           <td rowspan="8" style="width:220px; text-align:center;">
		  <c:choose>
		    <c:when test="${not empty productdto.product_img}">
		      <img src="${contextPath}/img/product/${productdto.product_img}" alt="${productdto.product_name}" />
		    </c:when>
		    <c:otherwise>
		      <img src="${contextPath}/img/placeholder.png" alt="이미지 없음" />
		    </c:otherwise>
		  </c:choose>
		
		  <div class="like-button-wrapper">
		    <!-- 찜하기 폼들 여기 배치 -->
		    <c:if test="${not empty sessionScope.loginUser.user_code}">
		      <c:if test="${not liked}">
		        <form id="likeFormUp" action="${contextPath}/product/LikeUp.do" method="post" style="display:inline;">
		          <input type="hidden" name="user_code" value="${sessionScope.loginUser.user_code}">
		          <input type="hidden" name="product_code" value="${productdto.product_code}">
		          <img src="${contextPath}/img/icon/zeroheart.jpg" alt="찜하기"
		               onclick="MyLike(false, ${sessionScope.loginUser.user_code}, ${productdto.seller_code})">
		        </form>
		      </c:if>
		      <c:if test="${liked}">
		        <form id="likeFormDown" action="${contextPath}/product/LikeDown.do" method="post" style="display:inline;">
		          <input type="hidden" name="user_code" value="${sessionScope.loginUser.user_code}">
		          <input type="hidden" name="product_code" value="${productdto.product_code}">
		          <img src="${contextPath}/img/icon/heartspo.jpg" alt="찜취소"
		               onclick="MyLike(true,${sessionScope.loginUser.user_code}, ${productdto.seller_code})">
		        </form>
		      </c:if>
		    </c:if>
		  </div>
		</td>
        </tr>
        <tr>
            <td>판매자</td>
            <td>${productdto.seller_name2}</td>
        </tr>
        <tr>
            <td>가격</td>
            <td>${productdto.price} 원</td>
        </tr>
        <tr>
            <td>지역</td>
            <td>${productdto.region}</td>
        </tr>
        <tr>
            <td>등록일</td>
            <td><fmt:formatDate value="${productdto.preg_date}" pattern="yyyy-MM-dd" /></td>
        </tr>
        <tr>
            <td>설명</td>
            <td>${productdto.description}</td>
        </tr>
        <tr>
            <td>조회수</td>
            <td>${productdto.hit}</td>
        </tr>
        <tr>
            <td>찜</td>
            <td>
                ${productdto.likes}
            </td>
        </tr>
        <tr>
            <td>상태</td>
            <td id="statusValue">${productdto.status}</td>
        </tr>
        <tr>
            <td>카테고리</td>
            <td>${productdto.category}</td>
        </tr>

        <tr>
            <td colspan="2" id="button" style="text-align:center;">
                <button class="btn-basic" style="margin-right:10px;"
                        onclick="location.href='${contextPath}/product/productList.do'">목록으로</button>

                <c:if test="${sessionScope.loginUser.user_code != productdto.seller_code}">
                    <c:if test="${empty sessionScope.loginUser}">
                        <button class="btn-basic finishButton" style="margin-right:10px;"
                                onclick="alert('로그인이 필요합니다.'); location.href='${contextPath}/user/login.do';">
                            대화하기
                        </button>
                        <button class="btn-purchase finishButton" style="margin-right:10px;"
                                onclick="alert('로그인이 필요합니다.'); location.href='${contextPath}/user/login.do';">
                            구매하기
                        </button>
                    </c:if>

                    <c:if test="${not empty sessionScope.loginUser}">
                        <form id="talkform" action="${productdto.url}" method="post" style="display:inline;margin-right:10px;">
                            <button type="submit" class="btn-basic finishButton">대화하기</button>
                        </form>

                        <form id="dealform" action="${contextPath}/deal/dealInsert.do?product_code=${productdto.product_code}"
                              method="post" style="display:inline;margin-right:10px;" onsubmit="return openDealWindow(this);">
                            <button type="submit" class="btn-purchase finishButton">구매하기</button>
                        </form>
                    </c:if>
                </c:if>

                <c:if test="${sessionScope.loginUser.user_code == productdto.seller_code}">
                    <button class="btn-basic finishButton" style="margin-right:10px;"
                            onclick="location.href='${contextPath}/product/update.do?product_code=${productdto.product_code}'">
                        수정
                    </button>
                    <button class="btn-basic finishButton"
                            onclick="chkDel(${productdto.product_code},'${productdto.product_img}')">
                        삭제
                    </button>
                </c:if>
            </td>
        </tr>
        
    </table>

    <button id="reviewToggleBtn" type="button">리뷰 보기 ▼</button>

    <div id="reviewArea" class="review-area">
        <c:choose>
            <c:when test="${empty reviewList}">
                <p>등록된 리뷰가 없습니다.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="review" items="${reviewList}">
                    <div class="reviewItem">
                        <p><strong>작성자: </strong>${review.buyer_name2}</p>
                        <p><strong>평점: </strong>${review.rating} / 5</p>
                        <p style="white-space: pre-line;"><c:out value="${review.content}" /></p>
                        <p><strong>작성일: </strong>
                           <fmt:formatDate value="${review.created_at}" pattern="yyyy-MM-dd" /></p>
                        <c:if test="${not empty review.review_img && review.review_img != '사진없음'}">
                            <img src="${contextPath}/img/review/${review.review_img}" alt="리뷰 이미지" />
                        </c:if>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<%@ include file="../footer.jsp" %>
</body>
</html>
