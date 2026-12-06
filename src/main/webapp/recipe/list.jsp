<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 목록 - 메인 화면 (S-01). F-08, F-09
	지금은 화면 틀만 있다. 검색 폼과 목록 표는 F-08, F-09 에서 채운다.
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>레시피 목록 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<div class="page-head">
			<h2>레시피 목록</h2>
			<c:if test="${ not empty userVO }">
				<a class="btn" href="${ pageContext.request.contextPath }/recipe/write.do">레시피 등록</a>
			</c:if>
		</div>
		<p class="empty">등록된 레시피가 없습니다.</p>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
