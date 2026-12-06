<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 공통 상단 (S-00, UI-001). 로그인 상태에 따라 메뉴를 나눈다 (F-04, User-003) --%>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/resources/css/layout.css"/>
<div class="top">
	<div class="top-line">
		<a class="logo" href="${ pageContext.request.contextPath }/recipe/list.do">요리 레시피 공유</a>
		<c:if test="${ not empty userVO }">
			<span class="welcome">
				<c:if test="${ userVO.type eq 'S' }">관리자 </c:if><c:out value="${ userVO.name }"/>님 환영합니다
			</span>
		</c:if>
	</div>
	<nav class="menu">
		<a href="${ pageContext.request.contextPath }/recipe/list.do">레시피</a>
		<c:if test="${ not empty userVO }">
			<a href="${ pageContext.request.contextPath }/recipe/write.do">레시피 등록</a>
		</c:if>
		<a href="${ pageContext.request.contextPath }/notice/list.do">공지사항</a>
		<c:choose>
			<c:when test="${ empty userVO }">
				<a href="${ pageContext.request.contextPath }/join.do">회원가입</a>
				<a href="${ pageContext.request.contextPath }/login.do">로그인</a>
			</c:when>
			<c:otherwise>
				<a href="${ pageContext.request.contextPath }/mypage.do">마이페이지</a>
				<c:if test="${ userVO.type eq 'S' }">
					<a href="${ pageContext.request.contextPath }/admin/memberList.do">회원 관리</a>
				</c:if>
				<a href="${ pageContext.request.contextPath }/logout.do">로그아웃</a>
			</c:otherwise>
		</c:choose>
	</nav>
</div>
