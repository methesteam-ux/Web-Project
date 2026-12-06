<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	로그인 (S-06). F-02
	request : errorMsg (오류 문구), loginId (입력했던 아이디)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>로그인 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>로그인</h2>

		<c:if test="${ not empty errorMsg }">
			<p class="error-msg"><c:out value="${ errorMsg }"/></p>
		</c:if>

		<form action="${ pageContext.request.contextPath }/loginProcess.do" method="post">
			<table class="form">
				<tr>
					<th><label for="id">아이디</label></th>
					<td>
						<input type="text" id="id" name="id" maxlength="20" required
						       value="<c:out value='${ loginId }'/>" autocomplete="username">
					</td>
				</tr>
				<tr>
					<th><label for="password">비밀번호</label></th>
					<td>
						<input type="password" id="password" name="password" maxlength="20" required
						       autocomplete="current-password">
					</td>
				</tr>
			</table>
			<p>
				<button type="submit">로그인</button>
			</p>
		</form>

		<p>
			아직 회원이 아니신가요?
			<a href="${ pageContext.request.contextPath }/join.do">회원가입</a>
		</p>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
