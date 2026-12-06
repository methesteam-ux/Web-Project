<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	공지 등록·수정 폼의 입력칸 (S-11, S-12). writeForm.jsp, updateForm.jsp 가 <jsp:include> 로 넣는다.
	request : notice (입력했던 값 또는 수정 전 값)
	오류가 나도 입력한 값이 남도록 모든 칸에 notice 값을 다시 채운다 (UI-002).
--%>
<table class="form">
	<tr>
		<th><label for="title">제목</label></th>
		<td>
			<input type="text" id="title" name="title" maxlength="50" required size="50"
			       value="<c:out value='${ notice.title }'/>" placeholder="예) 사이트 이용 안내">
			<span class="help">최대 50자</span>
		</td>
	</tr>
	<tr>
		<th><label for="content">내용</label></th>
		<td>
			<textarea id="content" name="content" maxlength="1000" required
			          placeholder="공지 내용을 적어 주세요"><c:out value="${ notice.content }"/></textarea>
			<br><span class="help">여러 줄, 최대 1000자</span>
		</td>
	</tr>
</table>
