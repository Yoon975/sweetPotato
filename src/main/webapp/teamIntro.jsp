<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>팀 소개</title>
<style>
body {
  font-family: 'Segoe UI', '맑은 고딕', sans-serif;
  background-color: #FFF8F0;
  margin: 0;
  padding: 0;
  color: #333;
}

.team1, .team2 {
  max-width: 800px;
  margin: 50px auto;
  background-color: #FFFFFF;
  border: 1px solid #FFD2A6;
  border-radius: 12px;
  padding: 30px;
  box-shadow: 0 4px 12px rgba(255, 126, 54, 0.1);
}

.team1 p, .team2 p {
  font-size: 18px;
  line-height: 1.7;
  margin: 12px 0;
}

.team1 p:first-child,
.team2 p:first-child {
  font-size: 22px;
  font-weight: bold;
  color: #D35400;
  border-bottom: 2px solid #FFD2A6;
  padding-bottom: 10px;
  margin-bottom: 20px;
}

.yun {
  color: #FF6F00;
  font-weight: bold;
  font-size: 20px;
}
</style>
</head>
<body>
<%@ include file="/header.jsp" %>
<div class="team1">
	<p><b>팀 소개</b></p>
	<p>사회복지학과 22학번 막내 김선희입니다람쥐</p>
	<p>경영학과 <b class="yun">19학번</b> 윤영빈입니다 !!</p>
	<p>컴퓨터공학과 20학번 이동현입니둥.....</p>
	<p>컴퓨터SW학과 21학번 임창혁이다.</p>
	<p>컴퓨터SW학과 20학번 전기형. 나는야 기술팀장</p>
	<p>컴퓨터SW학과 20학번 전민규일까요??</p>
	<p>화학공학과 21학번 정원서입니다.</p>
	<p>경영학과 22학번 팀장 정주혜이지롱.</p>
</div>
<div class="team2">
	
	<p><b>팀 주제</b></p>
	<p>중고 거래 사이트 제작</p>
	<p>사용자가 손쉽게 중고 물품을 검색하고 등록, 수정, 삭제 및 거래할 수 있는 시스템 구현</p>
</div>
<%@ include file="/footer.jsp" %>
</body>
</html>