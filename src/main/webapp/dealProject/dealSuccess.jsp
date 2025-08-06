<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>거래 완료</title>
</head>
<body>
    <script>
        alert('거래가 정상적으로 등록되었습니다!');
        if (window.opener) {
            window.opener.location.reload();  // 부모창 새로고침
            window.close();                   // 팝업창 닫기
        }
    </script>
</body>
</html>