<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	공지 목록 (S-09). F-17
	request : noticeList (공지 목록: 번호, 제목, 작성자 이름, 등록일. 최근 공지가 위)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>공지사항 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>공지사항</h2>

		<c:choose>
			<c:when test="${ empty noticeList }">
				<p class="empty">등록된 공지가 없습니다.</p>
			</c:when>
			<c:otherwise>
				<table class="list">
					<tr>
						<th>번호</th>
						<th>제목</th>
						<th>작성자</th>
						<th>등록일</th>
					</tr>
					<c:forEach var="notice" items="${ noticeList }">
						<tr>
							<td>${ notice.no }</td>
							<td class="title">
								<a href="${ pageContext.request.contextPath }/notice/detail.do?no=${ notice.no }"><c:out value="${ notice.title }"/></a>
							</td>
							<td><c:out value="${ notice.writerName }"/></td>
							<td>${ notice.regDate }</td>
						</tr>
					</c:forEach>
				</table>
			</c:otherwise>
		</c:choose>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
