<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>   
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userLoginErr.css" />
<title>회원관리</title></head>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script>
$(function () {
    let isVisible = false;

    $('#togglePwIcon').on('click', function () {
        const pwInput = $('#user_pw');
        isVisible = !isVisible;

        pwInput.attr('type', isVisible ? 'text' : 'password');

        const contextPath = "${pageContext.request.contextPath}";
        const iconSrc = isVisible 
            ? contextPath + "/img/icon/passwordBlind.png" 
            : contextPath + "/img/icon/passwordSee.png";

        $(this).attr('src', iconSrc);
    });
});
</script>
<body>
<%@ include file="../header.jsp" %>
<div class="container">
	<h1>로그인 실패</h1>
	<hr>
	<h2>아이디와 비밀번호를 정확히 입력해 주세요</h2>
	<form action="${contextPath}/user/loginOk.do"
	 method="post">
	<table>
	<tr>
		<td>아이디</td>
		<td><input type="text" name="userid"></td>
	</tr>
	<tr>
	    <td>비밀번호</td>
		    <td>
		        <div class="password-wrapper">
		            <input type="password" name="user_pw" id="user_pw" placeholder="5자~20자">
		            <img src="${pageContext.request.contextPath}/img/icon/passwordSee.png" alt="비밀번호 보기"
		                 id="togglePwIcon" />
		        </div>
		    </td>
	</tr>
		<td colspan="2"><input type="submit" value="로그인">
		<a href="${contextPath}/user/insert.do"><input type="button" value="회원가입"></a>
		</td>
	</tr>	
	</table>
	</form>




</div>
<%@ include file="../footer.jsp" %>
</body>
</html>