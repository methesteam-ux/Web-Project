<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	마이페이지 (S-07). F-06
	request : member (아이디, 이름, 회원 구분, 가입일)
	"내가 쓴 레시피" 목록은 레시피 기능(2단계)이 생긴 뒤에 붙인다.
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
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
