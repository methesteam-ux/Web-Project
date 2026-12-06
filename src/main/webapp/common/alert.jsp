<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	알림 후 이동 (S-14, UI-002)
	컨트롤러가 request 에 msg(보여 줄 문장), url(이동할 주소, 컨텍스트 경로 뒤 부분)을 넣고 forward 한다.
	문장과 주소는 <c:out> 으로 숨은 요소에 넣고, 스크립트는 그 글자를 읽기만 한다.
	(스크립트 안에 값을 직접 쓰지 않으므로 따옴표나 특수문자가 있어도 안전하다. Sec-002)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>알림</title>
</head>
<body>
	<p id="msg" hidden><c:out value="${ msg }"/></p>
	<a id="next" hidden href="${ pageContext.request.contextPath }<c:out value='${ url }'/>">이동</a>
	<script>
		alert(document.getElementById('msg').textContent);
		// replace : 뒤로 가기를 눌러도 이 알림 화면으로 돌아오지 않게 한다
		location.replace(document.getElementById('next').href);
	</script>
</body>
</html>
