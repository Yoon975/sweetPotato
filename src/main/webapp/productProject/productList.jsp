<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>productList.jsp</title>

<!-- CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/productList.css" />
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/swiper@9/swiper-bundle.min.css" />

<!-- JS -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/productList.js"></script>
<script src="https://cdn.jsdelivr.net/npm/swiper@9/swiper-bundle.min.js"></script>


</head>
<body>   

<%@ include file="../header.jsp" %><br>

<div class="container">
<script>
  const toggleBtn = document.getElementById("toggleNoticeBtn");
  const noticeBox = document.getElementById("noticeBox");

  toggleBtn.onclick = function () {
    if (noticeBox.style.display === "none") {
      noticeBox.style.display = "block";
    } else {
      noticeBox.style.display = "none";
    }
  }
</script>
  <!-- 검색창 -->
  <form action="/mainproject/product/searchList.do" id="form" style="text-align:center; margin-bottom:30px;">
    <div class="search-wrapper">
      <span class="search-icon" aria-hidden="true"><div style="text-align:center; margin-bottom: 5px;">
  <button type="button" id="toggleDetailSearchBtn" class="btn-detail-search">▼</button>
</div></span>
      <input type="text" name="keyword" value="${keyword}" id="keyword" placeholder="상품명을 입력하세요" autocomplete="off" />
      <button type="submit" aria-label="검색" class="btn-search">
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="none" stroke="#f57c00" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="feather feather-search">
          <circle cx="11" cy="11" r="7"></circle>
          <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
        </svg>
      </button>
    </div>
  </form>
     
<form id="detailSearchForm" action="${contextPath}/product/selectCategory.do" method="get" style="display:none; max-width:1000px; margin: 0 auto 30px auto;">
  <div class="filter-wrapper-parent">
    <div class="filter-wrapper">

      <!-- 카테고리 필터 -->
      <div class="filter-group">
        <label for="category_code">카테고리</label>
        <select name="category_code" id="category_code">
          <option value="0">--선택--</option>
          <option value="1">디지털기기</option>
          <option value="2">생활가전</option>
          <option value="3">가구/인테리어</option>
          <option value="4">생활/주방</option>
          <option value="5">유아동</option>
          <option value="6">유아도서</option>
          <option value="7">여성의류</option>
          <option value="8">여성잡화</option>
          <option value="9">남성패션/잡화</option>
          <option value="10">뷰티/미용</option>
          <option value="11">스포츠/레저</option>
          <option value="12">취미/게임/음반</option>
          <option value="13">도서</option>
          <option value="14">티켓/교환권</option>
          <option value="15">가공식품</option>
          <option value="16">건강기능식품</option>
          <option value="17">반려동물용품</option>
          <option value="18">식물</option>
          <option value="19">기타 중고물품</option>
        </select>
      </div>

      <!-- 지역 필터 -->
      <div class="filter-group">
        <label for="region_code">지역</label>
        <select name="region_code" id="region_code">
          <option value="0">--선택--</option>
          <option value="1">서울특별시</option>
          <option value="2">대구광역시</option>
          <option value="3">부산광역시</option>
          <option value="4">대전광역시</option>
          <option value="5">광주광역시</option>
          <option value="6">경기도</option>
          <option value="7">강원도</option>
          <option value="8">전라도</option>
          <option value="9">충청도</option>
          <option value="10">경상도</option>
          <option value="11">제주도</option>
        </select>
      </div>

      <!-- 판매중 체크박스 -->
      <div class="filter-group" style="gap:5px;">
        <input type="checkbox" id="chkSellProduct" name="sellProduct" value="true" />
        <label for="chkSellProduct" style="white-space: nowrap; cursor:pointer;">판매중</label>
      </div>

      <!-- 나눔 체크박스 -->
      <div class="filter-group" style="gap:5px;">
        <input type="checkbox" id="chkFreeProduct" name="freeProduct" value="true" />
        <label for="chkFreeProduct" style="white-space: nowrap; cursor:pointer;">나눔</label>
      </div>

      <!-- 가격 범위 -->
      <div class="filter-group" style="align-items:center; gap:10px;">
        <b style="color:#b67e59; font-size:0.9rem; white-space: nowrap;">가격 :</b>
        <input type="number" name="price1" placeholder="min" min="0" />
        <span class="price-dash">~</span>
        <input type="number" name="price2" placeholder="max" min="0" />
      </div>

          <!-- 검색 버튼 -->
     <div class="filter-group submit-only">
        <input type="submit" value="검색" />
     </div>

    </div>
  </div>
</form>
<c:choose>
<c:when test="${empty sessionScope.loginUser.user_code}">
	<a class="floating-like" aria-label="찜 목록" onclick="alert('로그인이 필요합니다.'); location.href='${contextPath}/user/login.do';">
	  <span>💛</span>
	  <span>찜 목록</span>
	</a>
</c:when>
<c:otherwise>
    <a href="${contextPath}/user/productLike.do" class="floating-like" aria-label="찜 목록">
	  <span>💛</span>
	  <span>찜 목록</span>
	</a>
</c:otherwise>
</c:choose>



<%@ include file="./productLikeList.jsp" %>
<div class="product-list" id="productList">
  <c:choose>
    <c:when test="${empty productList}">
      <%@ include file="noProduct.jsp" %>
    </c:when>
    <c:otherwise>
      <c:forEach var="product" items="${productList}" varStatus="status">
        <div class="product ${status.index >= 20 ? 'hidden-product' : ''}">
          <a href="${pageContext.request.contextPath}/product/detail.do?product_code=${product.product_code}">
            <c:choose>
              <c:when test="${not empty product.product_img}">
                <img src="${pageContext.request.contextPath}/img/product/${product.product_img}" alt="${product.product_name}" />
              </c:when>
              <c:otherwise>
                <div class="no-image">이미지 없음</div>
              </c:otherwise>
            </c:choose>
            <strong>${product.product_name}</strong>
            <p>
              <c:choose>
                <c:when test="${product.price == 0}">무료</c:when>
                <c:otherwise>가격: ${product.price}원</c:otherwise>
              </c:choose>
            </p>
            <p>${product.status}</p>
            <p>${product.seller_name2}</p>
          </a>
        </div>
      </c:forEach>
    </c:otherwise>
  </c:choose>
</div>

<div class="more-btn-wrapper">
  <button id="loadMoreBtn" class="btn-detail-search">더보기</button>
</div>


<br><br>
<script>
  document.getElementById("toggleDetailSearchBtn").addEventListener("click", function() {
    const form = document.getElementById("detailSearchForm");
    if (form.style.display === "none" || form.style.display === "") {
      form.style.display = "block";
      this.textContent = "▲";
    } else {
      form.style.display = "none";
      this.textContent = "▼";
    }
  });
</script>

<%@ include file="../footer.jsp" %>
</body>
</html>
