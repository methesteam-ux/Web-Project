<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 등록 (S-03). F-11
	request : categoryList, errorMsg (오류 문구), recipe (입력했던 값)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>레시피 등록 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>레시피 등록</h2>

		<c:if test="${ not empty errorMsg }">
			<p class="error-msg"><c:out value="${ errorMsg }"/></p>
		</c:if>

		<form action="${ pageContext.request.contextPath }/recipe/writeProcess.do" method="post" enctype="multipart/form-data">
			<jsp:include page="/recipe/formFields.jsp" />
			<p>
				<button type="submit">등록</button>
				<a class="btn btn-sub" href="${ pageContext.request.contextPath }/recipe/list.do">취소</a>
			</p>
		</form>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
