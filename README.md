# Web-Project
요리 레시피 공유 사이트

## 필요한 jar

jar 파일은 Git에 올리지 않습니다. 아래 3개를 받아 `src/main/webapp/WEB-INF/lib/`에 넣습니다.

| 파일 | 버전 | 받는 곳 (Maven Central) |
|---|---|---|
| `ojdbc11.jar` | 23.26.4.0.0 | `com.oracle.database.jdbc:ojdbc11` (Oracle JDBC 드라이버) |
| `jakarta.servlet.jsp.jstl-api-3.0.2.jar` | 3.0.2 | `jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api` |
| `jakarta.servlet.jsp.jstl-3.0.1.jar` | 3.0.1 | `org.glassfish.web:jakarta.servlet.jsp.jstl` |

`servlet-api.jar`, `jsp-api.jar`는 Tomcat 11의 `lib` 폴더에 있는 것을 씁니다 (웹앱에 넣지 않음).
