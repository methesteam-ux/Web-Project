<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>myproject</title>
</head>
<body>
  <h1>JSP 동작 확인</h1>
  <p><c:out value="이 문장이 보이면 JSTL도 동작합니다." /></p>
  <p><a href="${pageContext.request.contextPath}/dbtest">DB 연결 테스트 (서블릿)</a></p>
</body>
</html>
