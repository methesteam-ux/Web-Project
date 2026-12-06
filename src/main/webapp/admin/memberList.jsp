<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	회원 관리 (S-13). F-19. 관리자만
	request : memberList (아이디, 이름, 회원 구분, 가입일. 최근 가입한 회원이 위)
	[강제 탈퇴]는 일반 회원 줄에만. 누르면 확인 창 (UI-004). 관리자 계정은 서버에서도 막는다 (F-20)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>회원 관리 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>회원 관리</h2>

		<p>전체 ${ memberList.size() }명</p>

		<table class="list">
			<tr>
				<th>아이디</th>
				<th>이름</th>
				<th>구분</th>
				<th>가입일</th>
				<th></th>
			</tr>
			<c:forEach var="member" items="${ memberList }">
				<tr>
					<td><c:out value="${ member.id }"/></td>
					<td><c:out value="${ member.name }"/></td>
					<td>
						<c:choose>
							<c:when test="${ member.type eq 'S' }">관리자</c:when>
							<c:otherwise>일반 회원</c:otherwise>
						</c:choose>
					</td>
					<td>${ member.regDate }</td>
					<td>
						<c:if test="${ member.type ne 'S' }">
							<form action="${ pageContext.request.contextPath }/admin/memberDeleteProcess.do" method="post"
							      onsubmit="return confirm('이 회원의 레시피, 댓글, 좋아요가 모두 삭제됩니다. 탈퇴시키겠습니까?');">
								<input type="hidden" name="id" value="<c:out value='${ member.id }'/>">
								<button type="submit" class="btn-danger btn-small">강제 탈퇴</button>
							</form>
						</c:if>
					</td>
				</tr>
			</c:forEach>
		</table>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
