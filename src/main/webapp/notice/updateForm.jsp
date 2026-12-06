<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	공지 수정 (S-12). F-22. 관리자만
	request : errorMsg (오류 문구), notice (수정 전 값 또는 입력했던 값, no 포함)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>공지 수정 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>공지 수정</h2>

		<c:if test="${ not empty errorMsg }">
			<p class="error-msg"><c:out value="${ errorMsg }"/></p>
		</c:if>

		<form action="${ pageContext.request.contextPath }/notice/updateProcess.do" method="post">
			<input type="hidden" name="no" value="${ notice.no }">
			<jsp:include page="/notice/formFields.jsp" />
			<p>
				<button type="submit">수정</button>
				<a class="btn btn-sub" href="${ pageContext.request.contextPath }/notice/detail.do?no=${ notice.no }">취소</a>
			</p>
		</form>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
