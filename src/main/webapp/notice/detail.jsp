<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	공지 상세 (S-10). F-18
	request : notice (제목, 작성자 이름, 등록일, 내용)
	버튼: [목록] 모두, [수정]·[삭제] 관리자만 (서버에서도 다시 확인)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title><c:out value="${ notice.title }"/> - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<div class="detail-head">
			<h2><c:out value="${ notice.title }"/></h2>
			<p class="meta">작성자 <c:out value="${ notice.writerName }"/> · ${ notice.regDate }</p>
		</div>

		<%-- 내용은 입력한 줄바꿈 그대로 (UI-005) --%>
		<div class="pre-wrap box"><c:out value="${ notice.content }"/></div>

		<div class="buttons">
			<a class="btn btn-sub" href="${ pageContext.request.contextPath }/notice/list.do">목록</a>
			<c:if test="${ userVO.type eq 'S' }">
				<a class="btn" href="${ pageContext.request.contextPath }/notice/update.do?no=${ notice.no }">수정</a>
				<%-- 삭제는 POST 로만 (Sec-005). 누르면 확인 창, [취소]면 보내지 않는다 (UI-004) --%>
				<form action="${ pageContext.request.contextPath }/notice/deleteProcess.do" method="post"
				      onsubmit="return confirm('공지를 삭제하시겠습니까?');">
					<input type="hidden" name="no" value="${ notice.no }">
					<button type="submit" class="btn-danger">삭제</button>
				</form>
			</c:if>
		</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
