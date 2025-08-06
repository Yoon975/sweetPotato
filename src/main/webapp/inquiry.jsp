<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>문의게시판 - 중고거래 사이트</title>
    
    
    <link rel="stylesheet" href="/mainproject/resources/css/header.css"/>
    <link rel="stylesheet" href="/mainproject/resources/css/Inquiry.css"/>
</head>
<body>
<%@ include file="/header.jsp" %>

<div class="container">
  <!-- 변경된 클래스명 -->
  <div class="inquiry-logo">
    <a href="https://discord.gg/JwYYg74n">
      <img src="${contextPath}/img/logo/logo.png" alt="로고">
    </a>
  </div>

  <div class="contact-text">
    관리자에게 문의하려면 로고를 클릭해주세요.
  </div>

  <div class="qna">
    <p>자주 묻는 QnA</p>

    <div class="qna-item">
      <div class="question">ID|PW를 잊었어요.</div>
      <div class="answer">
        현재 사이트에서는 ID|PW 찾기를 지원하지 않습니다.<br>
        관리자에게 문의를 남겨주세요.
      </div>
    </div>

    <div class="qna-item">
      <div class="question">상품이 등록되지 않아요.</div>
      <div class="answer">
        일시적인 오류일 수도 있습니다.<br>
        잠시 후 다시 등록해주세요.
      </div>
    </div>

    <div class="qna-item">
      <div class="question">구매사기를 당했어요.</div>
      <div class="answer">
        경찰에서 요청 시 판매자|구매자의 정보를 경찰에 전달합니다.<br>
        사기 발생 시 빨리 신고해주세요.
      </div>
    </div>
  </div>
</div>
<script src="${contextPath}/resources/js/Inquirysc.js"></script>
<%@ include file="/footer.jsp" %>
</body>
</html>
