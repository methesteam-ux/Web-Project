<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 목록 - 메인 화면 (S-01). F-08
	request : recipeList (레시피 목록), totalCount (건수)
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
		<h2>레시피 목록</h2>

		<div class="page-head">
			<p>전체 ${ totalCount }건</p>
			<c:if test="${ not empty userVO }">
				<a class="btn" href="${ pageContext.request.contextPath }/recipe/write.do">레시피 등록</a>
			</c:if>
		</div>

		<c:choose>
			<c:when test="${ empty recipeList }">
				<p class="empty">등록된 레시피가 없습니다.</p>
			</c:when>
			<c:otherwise>
				<table class="list">
					<tr>
						<th>사진</th>
						<th>분류</th>
						<th>제목</th>
						<th>작성자</th>
						<th>좋아요</th>
						<th>조회수</th>
						<th>등록일</th>
					</tr>
					<c:forEach var="recipe" items="${ recipeList }">
						<tr>
							<td>
								<c:choose>
									<c:when test="${ not empty recipe.photo }">
										<img class="thumb" alt="레시피 사진"
										     src="${ pageContext.request.contextPath }/upload/recipe/<c:out value='${ recipe.photo }'/>">
									</c:when>
									<c:otherwise>
										<img class="thumb" alt="사진 없음"
										     src="${ pageContext.request.contextPath }/resources/images/no-image.svg">
									</c:otherwise>
								</c:choose>
							</td>
							<td><c:out value="${ recipe.categoryName }"/></td>
							<td class="title">
								<a href="${ pageContext.request.contextPath }/recipe/detail.do?no=${ recipe.no }"><c:out value="${ recipe.title }"/></a>
							</td>
							<td><c:out value="${ recipe.writerName }"/></td>
							<td>${ recipe.likeCnt }</td>
							<td>${ recipe.viewCnt }</td>
							<td>${ recipe.regDate }</td>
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
