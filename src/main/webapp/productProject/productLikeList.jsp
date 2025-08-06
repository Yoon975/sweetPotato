<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>인기 상품</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/productLikeList.css" />
  <!-- Swiper 라이브러리 CDN -->
  <link rel="stylesheet" href="https://unpkg.com/swiper/swiper-bundle.min.css"/>
</head>

<body>
  <c:if test="${not empty bestProductList}">
    <h2 style="margin: 10px auto 10px; text-align: center; max-width: 1200px; padding: 30px; box-sizing: border-box;">🔥 인기 상품 TOP 9</h2>
    
    <div class="swiper bestSwiper">
      <div class="swiper-wrapper">
        <c:forEach var="product" items="${bestProductList}">
          <div class="swiper-slide">
            <a href="${contextPath}/product/detail.do?product_code=${product.product_code}">
              <div class="image-wrapper">
                <c:choose>
                  <c:when test="${not empty product.product_img}">
                    <img src="../img/product/${product.product_img}" alt="${product.product_name}" />
                  </c:when>
                  <c:otherwise>
                    <div class="no-image" style="width:100%; height:100%; display:flex; align-items:center; justify-content:center;">
                      이미지 없음
                    </div>
                  </c:otherwise>
                </c:choose>
              </div>
              <div class="slide-info">
                <strong title="${product.product_name}">${product.product_name}</strong>
                <p class="price">
                  <c:choose>
                    <c:when test="${product.price == 0}">무료</c:when>
                    <c:otherwise>가격: ${product.price}원</c:otherwise>
                  </c:choose>
                </p>
                <p class="status">${product.status}</p>
                <p class="seller">${product.seller_name2}</p>
              </div>
            </a>
          </div>
        </c:forEach>
      </div>

      <div class="swiper-pagination"></div>
      <div class="swiper-button-prev"></div>
      <div class="swiper-button-next"></div>
    </div>
  </c:if>

  <!-- Swiper JS -->
  <script src="https://unpkg.com/swiper/swiper-bundle.min.js"></script>
  <script>
  var bestSwiper = new Swiper(".bestSwiper", {
    slidesPerView: 3,        // 한 번에 3개 보임
    spaceBetween: 30,        // 슬라이드 간 간격
    slidesPerGroup: 3,       // 한 번에 3개씩 넘김
    centeredSlides: false,   // 가운데 정렬 ❌
    loop: false,             // 무한 반복 ❌
    pagination: {
      el: ".swiper-pagination",
      clickable: true,
    },
    navigation: {
      nextEl: ".swiper-button-next",
      prevEl: ".swiper-button-prev",
    },
  });
</script>
</body>
</html>
