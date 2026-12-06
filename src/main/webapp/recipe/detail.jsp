<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 상세 (S-02). F-10
	request : recipe (레시피)
	버튼: [목록] 모두, [수정] 작성자만, [삭제] 작성자·관리자 (F-13)
	좋아요 버튼·댓글 영역은 3단계(F-14~F-16)에서 붙인다.
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title><c:out value="${ recipe.title }"/> - 요리 레시피 공유</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>
	<section>
		<div class="detail-head">
			<span class="badge"><c:out value="${ recipe.categoryName }"/></span>
			<h2><c:out value="${ recipe.title }"/></h2>
			<p class="meta">
				작성자 <c:out value="${ recipe.writerName }"/>
				· ${ recipe.regDate }
				· 조회 ${ recipe.viewCnt }
				· 좋아요 ${ recipe.likeCnt }
			</p>
		</div>

		<div class="detail-top">
			<c:choose>
				<c:when test="${ not empty recipe.photo }">
					<img class="detail-photo" alt="레시피 사진"
					     src="${ pageContext.request.contextPath }/upload/recipe/<c:out value='${ recipe.photo }'/>">
				</c:when>
				<c:otherwise>
					<img class="detail-photo" alt="사진 없음"
					     src="${ pageContext.request.contextPath }/resources/images/no-image.svg">
				</c:otherwise>
			</c:choose>
			<table class="form">
				<tr>
					<th>한 줄 소개</th>
					<td><c:out value="${ recipe.summary }"/></td>
				</tr>
				<tr>
					<th>조리 시간</th>
					<td>${ recipe.cookTime }분</td>
				</tr>
			</table>
		</div>

		<div class="detail-cols">
			<div>
				<h3>재료</h3>
				<div class="pre-wrap box"><c:out value="${ recipe.ingredients }"/></div>
			</div>
			<div>
				<h3>조리 순서</h3>
				<div class="pre-wrap box"><c:out value="${ recipe.steps }"/></div>
			</div>
		</div>

		<p class="like-line">♥ 좋아요 ${ recipe.likeCnt }</p>

		<%-- 버튼은 권한별로 보여 준다. 그래도 서버(컨트롤러)에서 다시 검사한다 (User-004) --%>
		<c:set var="isWriter" value="${ not empty userVO and userVO.id eq recipe.writerId }"/>
		<p class="buttons">
			<a class="btn btn-sub" href="${ pageContext.request.contextPath }/recipe/list.do">목록</a>
			<c:if test="${ isWriter }">
				<a class="btn" href="${ pageContext.request.contextPath }/recipe/update.do?no=${ recipe.no }">수정</a>
			</c:if>
			<c:if test="${ isWriter or userVO.type eq 'S' }">
				<%-- 삭제는 POST 로만 (Sec-005). 누르면 확인 창, [취소]면 보내지 않는다 (UI-004) --%>
				<form action="${ pageContext.request.contextPath }/recipe/deleteProcess.do" method="post"
				      onsubmit="return confirm('레시피를 삭제하시겠습니까? 댓글과 좋아요도 함께 삭제됩니다.');">
					<input type="hidden" name="no" value="${ recipe.no }">
					<button type="submit" class="btn-danger">삭제</button>
				</form>
			</c:if>
		</p>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
