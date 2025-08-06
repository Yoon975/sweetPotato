<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>회원관리</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userUpdate.css" />
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/resources/js/userUpdate.js"></script>
<script>
$(function () {
    let isVisible = false;

    $(document).on('click', '#togglePwIcon', function () {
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
</head>
<body>
<%@ include file="../header.jsp" %>
<div class="container">
    <h1>회원정보 수정</h1>
    <hr>

    <form id="updateForm" action="${contextPath}/user/updateOk.do" method="post">
        <table>
            <tr>
                <td>아이디</td>
                <td><input type="text" name="user_id" id="user_id" value="${sessionScope.loginUser.user_id}" readonly></td>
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
            <tr>
                <td>닉네임</td>
                <td><input type="text" name="user_name2" id="user_name2" value="${sessionScope.loginUser.user_name2}" readonly></td>
            </tr>
            <tr>
                <td>이름</td>
                <td><input type="text" name="user_name" id="user_name" value="${sessionScope.loginUser.user_name}"></td>
            </tr>
            <tr>
                <td>전화번호</td>
                <td><input type="text" name="phone" id="phone" value="${sessionScope.loginUser.phone}" placeholder="하이폰(-) 없이 숫자만 입력하세요"></td>
            </tr>
            <tr>
                <td>이메일</td>
                <td>
                    <div class="email-input-group">
                        <input type="text" name="email_id" id="email_id" value="${fn:substringBefore(sessionScope.loginUser.email, '@')}">
                        <span class="at-symbol">@</span>
                        <select name="email_domain" id="email_domain">
                            <option value="naver.com">naver.com</option>
                            <option value="google.com">google.com</option>
                            <option value="daum.net">daum.net</option>
                            <option value="nate.com">nate.com</option>
                        </select>
                        <input type="hidden" name="email" id="email">
                    </div>
                </td>
            </tr>
            <tr>
                <td>지역</td>
                <td>
                    <select name="region" required>
                        <option value="서울특별시" ${sessionScope.loginUser.region == '서울특별시' ? 'selected' : ''}>서울특별시</option>
                        <option value="인천광역시" ${sessionScope.loginUser.region == '인천광역시' ? 'selected' : ''}>인천광역시</option>
                        <option value="대구광역시" ${sessionScope.loginUser.region == '대구광역시' ? 'selected' : ''}>대구광역시</option>
                        <option value="부산광역시" ${sessionScope.loginUser.region == '부산광역시' ? 'selected' : ''}>부산광역시</option>
                        <option value="대전광역시" ${sessionScope.loginUser.region == '대전광역시' ? 'selected' : ''}>대전광역시</option>
                        <option value="광주광역시" ${sessionScope.loginUser.region == '광주광역시' ? 'selected' : ''}>광주광역시</option>
                        <option value="울산광역시" ${sessionScope.loginUser.region == '울산광역시' ? 'selected' : ''}>울산광역시</option>
                        <option value="경기도" ${sessionScope.loginUser.region == '경기도' ? 'selected' : ''}>경기도</option>
                        <option value="강원도" ${sessionScope.loginUser.region == '강원도' ? 'selected' : ''}>강원도</option>
                        <option value="충청도" ${sessionScope.loginUser.region == '충청도' ? 'selected' : ''}>충청도</option>
                        <option value="전라도" ${sessionScope.loginUser.region == '전라도' ? 'selected' : ''}>전라도</option>
                        <option value="경상도" ${sessionScope.loginUser.region == '경상도' ? 'selected' : ''}>경상도</option>
                        <option value="제주도" ${sessionScope.loginUser.region == '제주도' ? 'selected' : ''}>제주도</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="button" value="등록" onclick="confirmUpdate()">
                    <input type="reset" value="다시작성">
                    <a href="${contextPath}/user/detail.do"><input type="button" value="취소"></a>
                </td>
            </tr>
        </table>
    </form>
</div>
<%@ include file="/footer.jsp" %>
</body>
</html>
