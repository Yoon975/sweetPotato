<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userInsert.css" />

<meta charset="UTF-8">
<title>회원가입</title>
<style>
    .active { background: lime; }
</style>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script>
$(function () {
    // 공통 유효성 검사 함수
    function validateInput(selector, message) {
        const value = $(selector).val().trim();
        if (!value) {
            alert(message);
            $(selector).focus();
            return false;
        }
        return true;
    }

    // 닉네임/아이디 중복 체크 이동 함수 (기존 검사 결과 메시지도 같이 전달)
    function checkDuplicate(type) {
        const id = $('#user_id').val().trim();
        const nick = $('#user_name2').val().trim();

        // 기존 검사 결과 메시지 읽기
        const msg = $('#msg').text().trim();
        const Idmsg = $('#Idmsg').text().trim();

        if (type === 'nickname') {
            if (!validateInput('#user_name2', "닉네임을 입력하세요")) return;
            location.href = "${pageContext.request.contextPath}/user/nicknameCk.do?id=" + encodeURIComponent(id)
                + "&nick=" + encodeURIComponent(nick)
                + "&idmsg=" + encodeURIComponent(Idmsg); // 기존 아이디 검사 결과도 전달
        }

        if (type === 'id') {
            if (!validateInput('#user_id', "아이디를 입력하세요")) return;
            location.href = "${pageContext.request.contextPath}/user/IdCk.do?id=" + encodeURIComponent(id)
                + "&nick=" + encodeURIComponent(nick)
                + "&msg=" + encodeURIComponent(msg); // 기존 닉네임 검사 결과도 전달
        }
    }

    // 입력 변경 시 중복 확인 상태 초기화
    $('#user_name2').on('input', function () {
        $('#nicknameChecked').val('false');
        $('#msg').text('');
    });

    $('#user_id').on('input', function () {
        $('#idChecked').val('false');
        $('#Idmsg').text('');
    });

    // 중복 확인 버튼 클릭
    $('#checkNicknameBtn').click(function () {
        checkDuplicate('nickname');
    });

    $('#checkIdBtn').click(function () {
        checkDuplicate('id');
    });

    // 회원가입 버튼 클릭
    $('#btn1').click(function () {
        if ($('#nicknameChecked').val() !== 'true') {
            alert("닉네임을 체크해주세요");
            return false;
        }

        if ($('#idChecked').val() !== 'true') {
            alert("아이디를 체크해주세요");
            return false;
        }

        if (!validateInput('#user_name2', "닉네임을 입력하세요")) return false;
        if (!validateInput('#user_name', "이름을 입력하세요")) return false;

        let name = $('#user_name').val().trim();
        if (/[()]/.test(name)) {
            alert("이름에 괄호 ( ) 는 사용할 수 없습니다.");
            $('#user_name').focus();
            return false;
        }

        if (!validateInput('#user_id', "아이디를 입력하세요")) return false;

        let pw = $('#user_pw').val();
        if (pw.length < 5) {
            alert("비밀번호는 5글자 이상이어야 합니다.");
            $('#user_pw').focus();
            return false;
        }
        if (pw.length > 20) {
            alert("비밀번호는 20글자 이하이어야 합니다.");
            $('#user_pw').focus();
            return false;
        }

        if (!validateInput('#user_pw', "비밀번호를 입력하세요")) return false;

        if (pw !== $('#user_pw1').val()) {
            alert("비밀번호를 정확히 입력하세요.");
            $('#user_pw1').focus();
            return false;
        }

        if (!validateInput('#phone', "전화번호를 입력하세요")) return false;
        if (!validateInput('#region', "지역을 선택하세요")) return false;

        if (!confirm("회원 가입하시겠습니까?")) return false;

        $('#form').submit();
    });
	//비밀번호 보기 토글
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
    <h1>회원가입</h1>
    <hr>

    <form action="${pageContext.request.contextPath}/user/insertOk.do" method="get" id="form" name="form">
        <!-- 상태 저장용 hidden input -->
        <input type="hidden" id="nicknameChecked" name="nicknameChecked" value="${msg eq '사용가능' ? 'true' : 'false'}" />
        <input type="hidden" id="idChecked" name="idChecked" value="${Idmsg eq '사용가능' ? 'true' : 'false'}" />

        <table>
            <tr>
                <td>닉네임</td>
                <td><input type="text" name="user_name2" id="user_name2" value="${nick != null ? nick : ''}"
                		placeholder="닉네임 변경 불가"></td>
                <td>
                    <button type="button" id="checkNicknameBtn">중복확인</button>
                    <span id="msg">${msg}</span>
                </td>
            </tr>
            <tr>
                <td>아이디</td>
                <td><input type="text" name="user_id" id="user_id" value="${id != null ? id : ''}"
                		placeholder="아이디 변경 불가"></td>
                <td>
                    <button type="button" id="checkIdBtn">중복확인</button>
                    <span id="Idmsg">${Idmsg}</span>
                </td>
            </tr>
            <tr>
                <td>이름</td>
                <td><input type="text" name="user_name" id="user_name" placeholder="() 사용 불가"></td>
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
                <td>비밀번호 확인</td>
                <td><input type="password" name="user_pw1" id="user_pw1" placeholder="위에 입력한 비밀번호를 다시 정확히 입력하세요"></td>
            </tr>
            <tr>
                <td>전화번호</td>
                <td><input type="text" name="phone" id="phone" placeholder="하이폰(-) 없이 숫자만 입력하세요"></td>
            </tr>
	        <tr>
			    <td>이메일</td>
			    <td>
			        <div class="email-input-group">
			            <input type="text" name="email_id" id="email_id" placeholder="이메일 아이디">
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
				<select name="region" id="region" required>
				    <option value="">-- 선택 --</option>
				    <option value="서울특별시">서울특별시</option>
				    <option value="인천광역시">인천광역시</option>
				    <option value="대전광역시">대전광역시</option>
				    <option value="대구광역시">대구광역시</option>
				    <option value="부산광역시">부산광역시</option>
				    <option value="광주광역시">광주광역시</option>
				    <option value="울산광역시">울산광역시</option>
				    <option value="경기도">경기도</option>
				    <option value="강원도">강원도</option>
				    <option value="충청도">충청도</option>
				    <option value="전라도">전라도</option>
				    <option value="경상도">경상도</option>
				    <option value="제주도">제주도</option>
				</select>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="button" value="등록" id="btn1">
                    <input type="reset" value="다시작성">
                </td>
            </tr>
        </table>
    </form>
</div>
<%@ include file="../footer.jsp" %>
</body>
</html>
