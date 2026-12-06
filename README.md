# 요리 레시피 공유 사이트 (Web-Project)

웹 프로그래밍(Java) 수업 개인 프로젝트입니다.
회원이 요리 레시피를 사진과 함께 올리고, 다른 사람의 레시피를 검색해서 보고, 댓글과 좋아요로 반응하는 사이트입니다.
관리자는 회원과 공지사항을 관리합니다.

- 수업 예제(Mission-WEB-MVC)의 MVC 구조를 그대로 따릅니다: `DispatcherServlet` → `HandlerMapping` → `Controller` → `Service` → `DAO` → JSP
- Spring, Maven 같은 프레임워크·빌드 도구 없이 Servlet, JSP(EL·JSTL), JDBC만 씁니다.
- 요구사항과 기능 ID는 [요구사항·기능 명세서](docs/1_요구사항/요구사항_명세.md) (v1.6)를 따릅니다.

## 주요 기능

필수 기능 요구사항 17개를 기능 23개(F-01~F-23)로 나눠 모두 구현했습니다.

| 구분 | 기능 | 요구사항 ID | 기능 ID | 사용자 |
|---|---|---|---|---|
| 회원 | 회원가입 (아이디 중복·형식 검사) | User-001 | F-01 | 비회원 |
| | 로그인·로그아웃 | User-002 | F-02, F-03 | 비회원 / 회원 |
| | 로그인 상태와 메뉴 표시 | User-003 | F-04 | 전체 |
| | 접근 제어 (로그인·작성자·관리자 검사) | User-004 | F-05 | 전체 |
| | 마이페이지 (내 정보, 내가 쓴 레시피) | User-005 | F-06 | 회원 |
| | 내 정보 수정 (이름, 비밀번호) | User-006 | F-07 | 회원 |
| 레시피 | 레시피 목록 (메인 화면) | Recipe-001 | F-08 | 전체 |
| | 제목 검색·카테고리 7개 | Recipe-002 | F-09 | 전체 |
| | 레시피 상세 (조회수, 댓글, 좋아요) | Recipe-003 | F-10 | 전체 |
| | 레시피 등록 (사진 jpg·png 5MB 이하) | Recipe-004 | F-11 | 회원 |
| | 레시피 수정·삭제 | Recipe-005 | F-12, F-13 | 작성자 (삭제는 관리자도) |
| 댓글 | 댓글 작성·삭제 | Cmt-001, Cmt-002 | F-14, F-15 | 회원 (삭제는 작성자·관리자) |
| 좋아요 | 좋아요·좋아요 취소 | Like-001 | F-16 | 회원 |
| 공지 | 공지 목록·상세 | Notice-001 | F-17, F-18 | 전체 |
| 관리자 | 회원 목록·강제 탈퇴 | Admin-001 | F-19, F-20 | 관리자 |
| | 공지 등록·수정·삭제 | Admin-002 | F-21~F-23 | 관리자 |

보안·사용성 (비기능 요구사항 27개 중 일부)

| 내용 | 요구사항 ID |
|---|---|
| 모든 SQL은 `PreparedStatement` | Sec-001 |
| 사용자가 입력한 값은 `<c:out>`으로 출력 (`<script>`가 실행되지 않음) | Sec-002 |
| 권한은 화면이 아니라 서버(컨트롤러)에서 다시 검사 | Sec-003 |
| 데이터를 바꾸는 요청은 POST로만 (`이름Process.do`) | Sec-005 |
| 비밀번호는 SHA-256 해시로 저장 | Sec-006 |
| 사진은 jpg·png, 5MB 이하만 | Sec-007 |
| 삭제 전 확인 창, 입력 오류는 같은 폼에 빨간 글씨로 | UI-002, UI-004 |

구현하지 않은 선택 기능 8개(User-007~009, Recipe-006~009, Cmt-003)는 명세서에 "미구현(선택)"으로 남겨 두었습니다.
요구사항별 구현 위치는 [구현_반영현황.md](docs/1_요구사항/구현_반영현황.md)에 있습니다.

## 개발 환경

| 항목 | 내용 |
|---|---|
| 운영체제 | Windows 10 |
| 편집기 | VS Code + Extension Pack for Java, Community Server Connectors(Tomcat), Oracle SQL Developer Extension |
| 언어 | Java 21 (JDK 21) |
| 웹 서버 | Apache Tomcat 11.0.29 |
| 웹 기술 | Jakarta Servlet 6, JSP, EL, JSTL 3.0 (`jakarta.tags.core`) |
| DB | Oracle AI Database 26ai Free (PDB `FREEPDB1`) |
| DB 연결 | JDBC (`ojdbc11.jar`) |
| 빌드 도구 | 없음 (VS Code가 `src/main/java`를 `bin`으로 컴파일) |
| 문자 인코딩 | UTF-8 |

## 실행 방법

### 1. 설치

- JDK 21, [Apache Tomcat 11.0.29](https://tomcat.apache.org/) (압축을 풀어 둠), Oracle AI Database 26ai Free
- VS Code와 확장 3개: Extension Pack for Java, Community Server Connectors, Oracle SQL Developer Extension for VS Code

### 2. 저장소 받기

```
git clone https://github.com/methesteam-ux/Web-Project.git
```

받은 폴더 이름이 사이트 주소의 컨텍스트 경로가 됩니다 (예: `Web-Project` → `http://localhost:8080/Web-Project/`).

### 3. jar 넣기

jar 파일은 Git에 올리지 않습니다. 아래 3개를 Maven Central에서 받아 `src/main/webapp/WEB-INF/lib/`에 넣습니다.

| 파일 | 버전 | 받는 곳 (Maven Central) |
|---|---|---|
| `ojdbc11.jar` | 23.26.4.0.0 | `com.oracle.database.jdbc:ojdbc11` (Oracle JDBC 드라이버) |
| `jakarta.servlet.jsp.jstl-api-3.0.2.jar` | 3.0.2 | `jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api` |
| `jakarta.servlet.jsp.jstl-3.0.1.jar` | 3.0.1 | `org.glassfish.web:jakarta.servlet.jsp.jstl` |

`servlet-api.jar`, `jsp-api.jar`는 Tomcat의 `lib` 폴더에 있는 것을 씁니다 (웹앱에 넣지 않음).

### 4. VS Code 설정 고치기

`.vscode/settings.json`의 경로 두 가지를 자기 PC에 맞게 고칩니다.

- `java.project.referencedLibraries`: Tomcat을 압축 푼 폴더의 `lib/servlet-api.jar`, `lib/jsp-api.jar`
- `java.configuration.runtimes`: JDK 21을 설치한 폴더. Tomcat이 Java 21로 실행되므로 컴파일도 JDK 21로 합니다 (다른 버전으로 컴파일하면 Tomcat이 클래스를 읽지 못해 503이 납니다)

고친 뒤 명령 팔레트(Ctrl+Shift+P)에서 **Java: Clean Java Language Server Workspace**를 한 번 실행하면 `bin`이 다시 만들어집니다.

### 5. DB 만들기 (SQL Developer 확장에서 순서대로)

| 순서 | 파일 | 접속 계정 | 하는 일 |
|---|---|---|---|
| 1 | [00_계정생성.sql](docs/3_DB/00_계정생성.sql) | SYSTEM (`FREEPDB1`) | 프로젝트 계정 `myproj` 만들기. 처음 한 번만, 파일 안의 비밀번호 `CHANGE_ME`를 바꿔서 실행 |
| 2 | [01_테이블생성.sql](docs/3_DB/01_테이블생성.sql) | myproj | 테이블 6개, 시퀀스 3개. 다시 실행하면 데이터가 모두 지워짐 |
| 3 | [02_샘플데이터.sql](docs/3_DB/02_샘플데이터.sql) | myproj | 카테고리 7개, 관리자 1명 (01 바로 뒤에 실행) |

### 6. db.properties 만들기

DB 접속 정보는 소스에 쓰지 않고 `src/main/webapp/WEB-INF/db.properties`에서 읽습니다 (Git 제외).
같은 폴더의 `db.properties.example`을 복사해 이름을 `db.properties`로 바꾸고, 5번에서 정한 계정과 비밀번호를 적습니다.

```properties
db.url=jdbc:oracle:thin:@//localhost:1521/FREEPDB1
db.user=myproj
db.password=00_계정생성.sql에서_정한_비밀번호
```

### 7. Tomcat 설정

Tomcat의 `conf/server.xml`에서 8080 `<Connector>`에 `maxSwallowSize="-1"`을 넣습니다.
20MB가 넘는 사진을 올렸을 때 Tomcat이 연결을 끊지 않고 끝까지 받아서, 브라우저에 공통 오류 화면이 보이게 하려는 설정입니다 (Sec-007).

```xml
<Connector port="8080" protocol="HTTP/1.1"
           connectionTimeout="20000"
           maxSwallowSize="-1"
           redirectPort="8443" />
```

### 8. Tomcat에 올리고 실행하기

1. VS Code의 **Servers** 보기에서 Community Server Connector로 Tomcat 11 서버를 만듭니다 (압축 푼 Tomcat 폴더 선택).
2. 서버를 오른쪽 클릭해 **Add Deployment**로 이 프로젝트 폴더를 추가합니다. `.rsp/rsp.assembly.json`에 따라 `src/main/webapp`은 웹앱 루트(`/`)로, `bin`은 `/WEB-INF/classes`로 복사됩니다.
3. 서버를 시작합니다. 코드를 고친 뒤에는 **Publish Server (Full)**로 다시 올립니다.
4. 브라우저에서 `http://localhost:8080/폴더이름/`을 엽니다. 메인 화면은 레시피 목록입니다.

| 계정 | 아이디 | 비밀번호 |
|---|---|---|
| 관리자 | `admin` | `admin` |
| 일반 회원 | 회원가입 화면에서 만듭니다 | 영문과 숫자를 섞어 8~20자 |

## 폴더 구조

```
Web-Project/
├─ src/main/java/kr/ac/kopo/
│  ├─ framework/     DispatcherServlet(*.do 요청 받기), HandlerMapping(주소 ↔ 컨트롤러 27개)
│  ├─ controller/    Controller 인터페이스와 컨트롤러 27개, 입력 검사 RecipeForm·NoticeForm
│  ├─ member/        dao · service · vo  (회원)
│  ├─ recipe/        dao · service · vo  (레시피)
│  ├─ category/      dao · service · vo  (카테고리)
│  ├─ comment/       dao · service · vo  (댓글)
│  ├─ like/          dao · service · vo  (좋아요)
│  ├─ notice/        dao · service · vo  (공지)
│  └─ util/          ConnectionFactory, JDBCClose, AccessUtil, InputCheck, PhotoUtil, PasswordUtil
├─ src/main/webapp/
│  ├─ index.jsp      메인(/) → /recipe/list.do
│  ├─ include/       topMenu.jsp, footer.jsp (모든 화면의 상단·하단)
│  ├─ common/        alert.jsp (알림 후 이동), error.jsp (공통 오류 화면)
│  ├─ member/  recipe/  notice/  admin/   화면 JSP
│  ├─ resources/     css/layout.css, images/no-image.svg
│  └─ WEB-INF/       web.xml, db.properties.example, lib/ (jar, Git 제외)
├─ docs/             요구사항·설계·DB 문서 (아래 표)
├─ guides/           커밋 규칙, 명세서 xlsx 생성 스크립트
├─ .vscode/          VS Code Java 설정 (소스·출력 폴더, 참조 jar, JDK 21)
├─ .rsp/             Tomcat 배포 설정
└─ 프로젝트URI정보.txt  기능 / URI / Controller / JSP 목록
```

## 설계 문서

| 문서 | 내용 |
|---|---|
| [요구사항_명세.md](docs/1_요구사항/요구사항_명세.md) | 요구사항 정의, 요구사항명세(기능·비기능), 기능명세서 F-01~F-23 (v1.6) |
| [레시피공유사이트_명세서.xlsx](docs/1_요구사항/레시피공유사이트_명세서.xlsx) | 위 명세서의 제출용 엑셀 (수업 양식) |
| [구현_반영현황.md](docs/1_요구사항/구현_반영현황.md) | 요구사항 ID별 구현 상태·위치, 수업 범위 밖 기술, 명세와 달라진 점 |
| [유스케이스_다이어그램.drawio](docs/2_설계/유스케이스_다이어그램.drawio) | 비회원·회원·관리자별 기능 |
| [ERD.md](docs/2_설계/ERD.md) | 테이블 관계도 (Mermaid) |
| [테이블_정의서.md](docs/2_설계/테이블_정의서.md) | 테이블 6개의 컬럼·제약조건·시퀀스 |
| [화면설계서.md](docs/2_설계/화면설계서.md) | 화면 S-00~S-15, URI별 접근 권한, 화면 이동 흐름 |
| [MVC_구조도.drawio](docs/2_설계/MVC_구조도.drawio) | 요청 하나가 처리되는 흐름 |
| [클래스_다이어그램.drawio](docs/2_설계/클래스_다이어그램.drawio) | 레시피 등록 기능의 클래스와 메서드 |
| [발표용/](docs/2_설계/발표용/) | 발표 슬라이드용으로 줄인 그림 4장 (유스케이스, ERD, MVC, 클래스). 16:9, 이름만 |
| [프로젝트URI정보.txt](프로젝트URI정보.txt) | 주소 27개와 컨트롤러·JSP |
| [docs/3_DB/](docs/3_DB/) | DB 스크립트 00 → 01 → 02 |
| [진행현황.md](docs/진행현황.md) | 작업 진행 기록 |
| [커밋_규칙.md](guides/커밋_규칙.md) | 커밋 메시지 규칙 |

`.drawio` 파일은 [draw.io](https://app.diagrams.net/)나 VS Code의 Draw.io Integration 확장으로 엽니다.
