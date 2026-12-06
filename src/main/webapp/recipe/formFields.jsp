<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
	레시피 등록·수정 폼의 입력칸 (S-03, S-04). writeForm.jsp, updateForm.jsp 가 <jsp:include> 로 넣는다.
	request : categoryList (카테고리 목록), recipe (입력했던 값 또는 수정 전 값), cookTimeText (입력했던 조리 시간 글자)
	오류가 나도 입력한 값이 남도록 모든 칸에 recipe 값을 다시 채운다 (UI-002).
--%>
<table class="form">
	<tr>
		<th><label for="categoryNo">카테고리</label></th>
		<td>
			<select id="categoryNo" name="categoryNo" required>
				<option value="">선택하세요</option>
				<c:forEach var="category" items="${ categoryList }">
					<option value="${ category.categoryNo }"
						${ category.categoryNo == recipe.categoryNo ? 'selected' : '' }><c:out value="${ category.name }"/></option>
				</c:forEach>
			</select>
		</td>
	</tr>
	<tr>
		<th><label for="title">제목</label></th>
		<td>
			<input type="text" id="title" name="title" maxlength="50" required size="40"
			       value="<c:out value='${ recipe.title }'/>" placeholder="예) 돼지고기 김치찌개">
			<span class="help">최대 50자</span>
		</td>
	</tr>
	<tr>
		<th><label for="summary">한 줄 소개</label></th>
		<td>
			<input type="text" id="summary" name="summary" maxlength="100" size="40"
			       value="<c:out value='${ recipe.summary }'/>" placeholder="예) 돼지고기를 듬뿍 넣은 얼큰한 찌개">
			<span class="help">선택, 최대 100자</span>
		</td>
	</tr>
	<tr>
		<th><label for="cookTime">조리 시간</label></th>
		<td>
			<c:choose>
				<c:when test="${ cookTimeText != null }"><c:set var="cookTimeValue" value="${ cookTimeText }"/></c:when>
				<c:when test="${ recipe.cookTime > 0 }"><c:set var="cookTimeValue" value="${ recipe.cookTime }"/></c:when>
				<c:otherwise><c:set var="cookTimeValue" value=""/></c:otherwise>
			</c:choose>
			<input type="number" id="cookTime" name="cookTime" min="1" max="600" required
			       value="<c:out value='${ cookTimeValue }'/>" placeholder="30"> 분
			<span class="help">1~600</span>
		</td>
	</tr>
	<tr>
		<th><label for="ingredients">재료</label></th>
		<td>
			<textarea id="ingredients" name="ingredients" maxlength="500" required
			          placeholder="예) 김치 200g (한 줄에 재료 하나씩)"><c:out value="${ recipe.ingredients }"/></textarea>
			<br><span class="help">여러 줄, 최대 500자</span>
		</td>
	</tr>
	<tr>
		<th><label for="steps">조리 순서</label></th>
		<td>
			<textarea id="steps" name="steps" maxlength="1000" required
			          placeholder="한 줄에 한 단계씩 적어 주세요"><c:out value="${ recipe.steps }"/></textarea>
			<br><span class="help">여러 줄, 최대 1000자</span>
		</td>
	</tr>
</table>
