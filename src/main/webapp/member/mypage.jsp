<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	마이페이지 (S-07). F-06
	request : member (아이디, 이름, 회원 구분, 가입일), myRecipeList (내가 쓴 레시피, 최신순)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>마이페이지 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>마이페이지</h2>

		<h3>내 정보</h3>
		<table class="form">
			<tr>
				<th>아이디</th>
				<td><c:out value="${ member.id }"/></td>
			</tr>
			<tr>
				<th>이름</th>
				<td><c:out value="${ member.name }"/></td>
			</tr>
			<tr>
				<th>회원 구분</th>
				<td>
					<c:choose>
						<c:when test="${ member.type eq 'S' }">관리자</c:when>
						<c:otherwise>일반 회원</c:otherwise>
					</c:choose>
				</td>
			</tr>
			<tr>
				<th>가입일</th>
				<td><c:out value="${ member.regDate }"/></td>
			</tr>
		</table>
		<p>
			<a class="btn" href="${ pageContext.request.contextPath }/myInfoUpdate.do">내 정보 수정</a>
		</p>

		<h3>내가 쓴 레시피</h3>
		<c:choose>
			<c:when test="${ empty myRecipeList }">
				<p class="empty">아직 등록한 레시피가 없습니다.</p>
			</c:when>
			<c:otherwise>
				<table class="list">
					<tr>
						<th>제목</th>
						<th>분류</th>
						<th>좋아요</th>
						<th>조회수</th>
						<th>등록일</th>
					</tr>
					<c:forEach var="recipe" items="${ myRecipeList }">
						<tr>
							<td class="title">
								<a href="${ pageContext.request.contextPath }/recipe/detail.do?no=${ recipe.no }"><c:out value="${ recipe.title }"/></a>
							</td>
							<td><c:out value="${ recipe.categoryName }"/></td>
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
