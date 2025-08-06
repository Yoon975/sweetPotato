<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8" />
<title>Footer</title>
<link rel="stylesheet" href="${contextPath}/resources/css/footer.css" />
</head>
<body>

<footer>
  <div class="footer-container">
    <div class="footer1">
      <p><b>(주) 당근마켓</b></p>
      <p><b>팀원</b> | 김선희 윤영빈 이동현 임창혁 전기형 전민규 정원서 정주혜</p>
      <p><b>주소</b> | 경상북도 경산시 진량읍 대구대로 201 (호박고구마켓)</p>
      <p><b>문의</b> | projectspo@naver.com</p>
    </div>

    <div class="footer2">
      <p><a href="${contextPath}/teamIntro.jsp"><b>Team 소개</b></a></p>
      <p><a href="${contextPath}/inquiry.jsp"><b>고객센터</b></a></p>
    </div>

  </div>

  <div class="footer3">
    <!-- 공지사항 버튼 -->
    <button type="button" onclick="openNoticePopup()">📢 공지사항</button>
  </div>

  <div>
    &copy; 2025 Daegu University project, Group 1
  </div>
</footer>

<script>
  function openNoticePopup() {
    window.open(
      '${contextPath}/notice.jsp',
      '공지사항',
      'width=700,height=600,scrollbars=yes,resizable=yes'
    );
  }
</script>

</body>
</html>
