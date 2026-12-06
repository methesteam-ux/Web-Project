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

## Tomcat 설정

- Tomcat은 Java 21로 실행합니다. VS Code도 JDK 21로 컴파일하도록 `.vscode/settings.json`의 `java.configuration.runtimes`에 JDK 21 경로를 적습니다 (다른 버전으로 컴파일하면 Tomcat이 클래스를 읽지 못해 503이 납니다).
- `conf/server.xml`의 8080 `<Connector>`에 `maxSwallowSize="-1"`을 넣습니다. 20MB가 넘는 사진을 올렸을 때 Tomcat이 연결을 끊지 않고 끝까지 받아서, 브라우저에 공통 오류 화면이 보이게 하려는 설정입니다 (Sec-007).

```xml
<Connector port="8080" protocol="HTTP/1.1"
           connectionTimeout="20000"
           maxSwallowSize="-1"
           redirectPort="8443" />
```
