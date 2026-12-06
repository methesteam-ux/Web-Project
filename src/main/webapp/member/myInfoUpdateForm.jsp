<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	내 정보 수정 (S-08). F-07
	request : member (아이디, 회원 구분, 이름), errorMsg (오류 문구)
	아이디·회원 구분은 바꿀 수 없어서 글자로만 보여 준다. 비밀번호 칸은 항상 비워 둔다.
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>내 정보 수정 - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<h2>내 정보 수정</h2>

		<c:if test="${ not empty errorMsg }">
			<p class="error-msg"><c:out value="${ errorMsg }"/></p>
		</c:if>

		<form action="${ pageContext.request.contextPath }/myInfoUpdateProcess.do" method="post">
			<table class="form">
				<tr>
					<th>아이디</th>
					<td><c:out value="${ member.id }"/> <span class="help">(바꿀 수 없음)</span></td>
				</tr>
				<tr>
					<th>회원 구분</th>
					<td>
						<c:choose>
							<c:when test="${ member.type eq 'S' }">관리자</c:when>
							<c:otherwise>일반 회원</c:otherwise>
						</c:choose>
						<span class="help">(바꿀 수 없음)</span>
					</td>
				</tr>
				<tr>
					<th><label for="name">이름</label></th>
					<td>
						<input type="text" id="name" name="name" maxlength="10" required
						       value="<c:out value='${ member.name }'/>">
						<span class="help">한글·영문·숫자 2~10자</span>
					</td>
				</tr>
				<tr>
					<th><label for="currentPassword">현재 비밀번호</label></th>
					<td>
						<input type="password" id="currentPassword" name="currentPassword" maxlength="20" required
						       autocomplete="current-password">
						<span class="help">(필수)</span>
					</td>
				</tr>
				<tr>
					<th><label for="newPassword">새 비밀번호</label></th>
					<td>
						<input type="password" id="newPassword" name="newPassword" maxlength="20"
						       autocomplete="new-password">
						<span class="help">바꿀 때만 입력. 영문과 숫자를 섞어 8~20자</span>
					</td>
				</tr>
				<tr>
					<th><label for="newPasswordCheck">새 비밀번호 확인</label></th>
					<td>
						<input type="password" id="newPasswordCheck" name="newPasswordCheck" maxlength="20"
						       autocomplete="new-password">
					</td>
				</tr>
			</table>
			<p>
				<button type="submit">수정</button>
				<a class="btn btn-sub" href="${ pageContext.request.contextPath }/mypage.do">취소</a>
			</p>
		</form>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
