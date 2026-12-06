<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 상세 (S-02). F-10
	request : recipe (레시피), commentList (댓글 목록), liked (로그인했을 때 내가 좋아요했는지)
	버튼: [목록] 모두, [수정] 작성자만, [삭제] 작성자·관리자 (F-13)
	좋아요(F-16)·댓글 등록(F-14)은 로그인한 사용자만, 댓글 [삭제](F-15)는 댓글 작성자·관리자만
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

		<%-- 좋아요 (Like-001). 폼으로 보내고 처리 뒤 이 화면으로 돌아온다 (화면 전체가 새로 그려짐) --%>
		<div class="like-line">
			♥ 좋아요 ${ recipe.likeCnt }
			<c:choose>
				<c:when test="${ not empty userVO }">
					<form class="inline" action="${ pageContext.request.contextPath }/like/toggleProcess.do" method="post">
						<input type="hidden" name="recipeNo" value="${ recipe.no }">
						<c:choose>
							<c:when test="${ liked }"><button type="submit" class="btn-sub">좋아요 취소</button></c:when>
							<c:otherwise><button type="submit">좋아요</button></c:otherwise>
						</c:choose>
					</form>
				</c:when>
				<c:otherwise>
					<span class="help">로그인하면 좋아요를 누를 수 있습니다.</span>
				</c:otherwise>
			</c:choose>
		</div>

		<%-- 버튼은 권한별로 보여 준다. 그래도 서버(컨트롤러)에서 다시 검사한다 (User-004) --%>
		<c:set var="isWriter" value="${ not empty userVO and userVO.id eq recipe.writerId }"/>
		<div class="buttons">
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
		</div>

		<%-- 댓글 (Cmt-001). 누구나 보고, 로그인한 사용자만 쓴다 --%>
		<div class="comments">
			<h3>댓글 ${ commentList.size() }개</h3>
			<c:choose>
				<c:when test="${ empty commentList }">
					<p class="empty">첫 댓글을 남겨 보세요.</p>
				</c:when>
				<c:otherwise>
					<ul class="comment-list">
						<c:forEach var="comment" items="${ commentList }">
							<li>
								<div class="meta">
									<c:out value="${ comment.writerName }"/> · ${ comment.regDate }
									<%-- 댓글 작성자와 관리자에게만 [삭제]. 서버에서 다시 검사한다 (Cmt-002) --%>
									<c:if test="${ not empty userVO and (userVO.id eq comment.writerId or userVO.type eq 'S') }">
										<form class="inline" action="${ pageContext.request.contextPath }/comment/deleteProcess.do" method="post"
										      onsubmit="return confirm('댓글을 삭제하시겠습니까?');">
											<input type="hidden" name="commentNo" value="${ comment.no }">
											<input type="hidden" name="recipeNo" value="${ recipe.no }">
											<button type="submit" class="btn-danger btn-small">삭제</button>
										</form>
									</c:if>
								</div>
								<div class="pre-wrap"><c:out value="${ comment.content }"/></div>
							</li>
						</c:forEach>
					</ul>
				</c:otherwise>
			</c:choose>

			<c:choose>
				<c:when test="${ not empty userVO }">
					<form class="comment-form" action="${ pageContext.request.contextPath }/comment/writeProcess.do" method="post">
						<input type="hidden" name="recipeNo" value="${ recipe.no }">
						<textarea name="content" maxlength="300" required placeholder="댓글을 입력하세요 (최대 300자)"></textarea>
						<button type="submit">등록</button>
					</form>
				</c:when>
				<c:otherwise>
					<p class="help">
						댓글을 쓰려면 로그인하세요.
						<a class="btn btn-sub" href="${ pageContext.request.contextPath }/login.do">로그인</a>
					</p>
				</c:otherwise>
			</c:choose>
		</div>
	</section>
	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
