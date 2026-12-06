<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	회원가입 (S-05). F-01
	request : errorMsg (오류 문구), member (입력했던 아이디·이름)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>회원가입 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>회원가입</h2>

		<c:if test="${ not empty errorMsg }">
			<p class="error-msg"><c:out value="${ errorMsg }"/></p>
		</c:if>

		<form action="${ pageContext.request.contextPath }/joinProcess.do" method="post">
			<table class="form">
				<tr>
					<th><label for="id">아이디</label></th>
					<td>
						<input type="text" id="id" name="id" maxlength="20" required
						       value="<c:out value='${ member.id }'/>" placeholder="예) cook01">
						<span class="help">영문 소문자로 시작, 영문 소문자·숫자 4~20자</span>
					</td>
				</tr>
				<tr>
					<th><label for="password">비밀번호</label></th>
					<td>
						<input type="password" id="password" name="password" maxlength="20" required
						       autocomplete="new-password">
						<span class="help">영문과 숫자를 섞어 8~20자</span>
					</td>
				</tr>
				<tr>
					<th><label for="passwordCheck">비밀번호 확인</label></th>
					<td>
						<input type="password" id="passwordCheck" name="passwordCheck" maxlength="20" required
						       autocomplete="new-password">
					</td>
				</tr>
				<tr>
					<th><label for="name">이름</label></th>
					<td>
						<input type="text" id="name" name="name" maxlength="10" required
						       value="<c:out value='${ member.name }'/>" placeholder="예) 홍길동">
						<span class="help">한글·영문·숫자 2~10자</span>
					</td>
				</tr>
			</table>
			<p>
				<button type="submit">가입하기</button>
				<a class="btn btn-sub" href="${ pageContext.request.contextPath }/recipe/list.do">취소</a>
			</p>
		</form>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
