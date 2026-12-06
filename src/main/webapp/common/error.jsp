<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	공통 오류 화면 (S-15, UI-002). web.xml 의 <error-page> 로 온다.
	오류 내용은 화면에 보여 주지 않는다 (DispatcherServlet 이 서버 로그에 남김).
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>오류 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<div class="error-box">
			<c:choose>
				<c:when test="${ pageContext.errorData.statusCode == 404 }">
					<p>요청하신 주소를 찾을 수 없습니다.</p>
				</c:when>
				<c:otherwise>
					<p>처리 중 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.</p>
				</c:otherwise>
			</c:choose>
			<a class="btn" href="${ pageContext.request.contextPath }/recipe/list.do">메인으로</a>
		</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
