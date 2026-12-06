-- =====================================================================
-- 00_계정생성.sql : 프로젝트용 DB 계정 만들기
-- ---------------------------------------------------------------------
-- 다른 PC에서 처음 설정할 때만 실행합니다. 이미 계정이 있으면 건너뜁니다.
-- 실행 계정 : SYSTEM (관리자 계정)
-- 접속 대상 : PDB FREEPDB1  (서비스 이름 FREEPDB1 로 접속)
--             CDB(FREE)로 접속했다면 아래 ALTER SESSION 줄의 주석을 풀고 실행합니다.
-- 실행 뒤  : WEB-INF/db.properties.example 을 db.properties 로 복사하고
--            db.user / db.password 를 아래에서 정한 값으로 채웁니다.
-- =====================================================================

-- ALTER SESSION SET CONTAINER = FREEPDB1;

-- 1. 계정 만들기 (비밀번호 CHANGE_ME 는 꼭 바꿔서 실행)
CREATE USER myproj IDENTIFIED BY "CHANGE_ME"
    DEFAULT TABLESPACE users
    QUOTA UNLIMITED ON users;

-- 2. 권한 주기 : 접속, 테이블·시퀀스 만들기
GRANT CREATE SESSION, CREATE TABLE, CREATE SEQUENCE TO myproj;

-- 3. 확인 : 한 줄이 나오면 성공
SELECT username, default_tablespace, account_status
  FROM dba_users
 WHERE username = 'MYPROJ';
