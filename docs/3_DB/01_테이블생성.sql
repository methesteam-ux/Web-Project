-- =====================================================================
-- 01_테이블생성.sql : 테이블 6개, 시퀀스 3개, 제약조건 만들기
-- ---------------------------------------------------------------------
-- 실행 계정 : myproj (FREEPDB1)
-- 다시 실행해도 됩니다. 맨 앞에서 기존 테이블·시퀀스를 지우고 새로 만듭니다.
--   주의: 다시 실행하면 들어 있던 데이터가 모두 지워집니다.
--         이 파일을 실행한 뒤에는 꼭 02_샘플데이터.sql 도 실행합니다.
-- DROP ... IF EXISTS 는 Oracle 23ai 부터 쓸 수 있는 문법입니다 (없으면 오류 없이 넘어감).
-- 기준 문서 : docs/2_설계/테이블_정의서.md, 요구사항 Data-001~004
-- =====================================================================

-- ---------------------------------------------------------------------
-- 0. 지우기 (자식 테이블부터)
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS t_like PURGE;
DROP TABLE IF EXISTS t_comment PURGE;
DROP TABLE IF EXISTS t_recipe PURGE;
DROP TABLE IF EXISTS t_notice PURGE;
DROP TABLE IF EXISTS t_category PURGE;
DROP TABLE IF EXISTS t_member PURGE;

DROP SEQUENCE IF EXISTS seq_t_recipe_no;
DROP SEQUENCE IF EXISTS seq_t_comment_no;
DROP SEQUENCE IF EXISTS seq_t_notice_no;

-- ---------------------------------------------------------------------
-- 1. 회원 (User-001~006, Sec-006)
-- ---------------------------------------------------------------------
CREATE TABLE t_member (
      id        VARCHAR2(20 CHAR)
    , password  VARCHAR2(64 CHAR)  NOT NULL      -- SHA-256 해시 (16진수 소문자 64자)
    , name      VARCHAR2(10 CHAR)  NOT NULL
    , type      CHAR(1)            DEFAULT 'U' NOT NULL   -- S 관리자, U 일반 회원
    , reg_date  DATE               DEFAULT SYSDATE NOT NULL
    , CONSTRAINT pk_t_member PRIMARY KEY (id)
    , CONSTRAINT ck_t_member_type CHECK (type IN ('S', 'U'))
);

-- ---------------------------------------------------------------------
-- 2. 카테고리 (Data-004) - 데이터는 02_샘플데이터.sql
-- ---------------------------------------------------------------------
CREATE TABLE t_category (
      category_no  NUMBER(2)
    , name         VARCHAR2(10 CHAR)  NOT NULL
    , CONSTRAINT pk_t_category PRIMARY KEY (category_no)
    , CONSTRAINT uk_t_category_name UNIQUE (name)
);

-- ---------------------------------------------------------------------
-- 3. 레시피 (Recipe-001~005, File-003, Data-002)
-- ---------------------------------------------------------------------
CREATE TABLE t_recipe (
      no           NUMBER(7)
    , category_no  NUMBER(2)            NOT NULL
    , writer_id    VARCHAR2(20 CHAR)    NOT NULL
    , title        VARCHAR2(50 CHAR)    NOT NULL
    , summary      VARCHAR2(100 CHAR)                 -- 선택 입력
    , cook_time    NUMBER(3)            NOT NULL      -- 분
    , ingredients  VARCHAR2(500 CHAR)   NOT NULL
    , steps        VARCHAR2(1000 CHAR)  NOT NULL
    , photo        VARCHAR2(100 CHAR)                 -- 사진 저장 이름, 없으면 NULL
    , view_cnt     NUMBER(9)            DEFAULT 0 NOT NULL
    , reg_date     DATE                 DEFAULT SYSDATE NOT NULL
    , CONSTRAINT pk_t_recipe PRIMARY KEY (no)
    , CONSTRAINT fk_t_recipe_category FOREIGN KEY (category_no)
          REFERENCES t_category (category_no)
    , CONSTRAINT fk_t_recipe_member FOREIGN KEY (writer_id)
          REFERENCES t_member (id) ON DELETE CASCADE
    , CONSTRAINT ck_t_recipe_cook_time CHECK (cook_time BETWEEN 1 AND 600)
);

CREATE SEQUENCE seq_t_recipe_no NOCACHE;

-- ---------------------------------------------------------------------
-- 4. 댓글 (Cmt-001, Cmt-002, Data-002)
-- ---------------------------------------------------------------------
CREATE TABLE t_comment (
      no         NUMBER(9)
    , recipe_no  NUMBER(7)           NOT NULL
    , writer_id  VARCHAR2(20 CHAR)   NOT NULL
    , content    VARCHAR2(300 CHAR)  NOT NULL
    , reg_date   DATE                DEFAULT SYSDATE NOT NULL
    , CONSTRAINT pk_t_comment PRIMARY KEY (no)
    , CONSTRAINT fk_t_comment_recipe FOREIGN KEY (recipe_no)
          REFERENCES t_recipe (no) ON DELETE CASCADE
    , CONSTRAINT fk_t_comment_member FOREIGN KEY (writer_id)
          REFERENCES t_member (id) ON DELETE CASCADE
);

CREATE SEQUENCE seq_t_comment_no NOCACHE;

-- ---------------------------------------------------------------------
-- 5. 좋아요 (Like-001, Data-002, Data-003)
-- ---------------------------------------------------------------------
CREATE TABLE t_like (
      recipe_no  NUMBER(7)          NOT NULL
    , member_id  VARCHAR2(20 CHAR)  NOT NULL
    , reg_date   DATE               DEFAULT SYSDATE NOT NULL
    , CONSTRAINT pk_t_like PRIMARY KEY (recipe_no, member_id)
    , CONSTRAINT fk_t_like_recipe FOREIGN KEY (recipe_no)
          REFERENCES t_recipe (no) ON DELETE CASCADE
    , CONSTRAINT fk_t_like_member FOREIGN KEY (member_id)
          REFERENCES t_member (id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------------
-- 6. 공지 (Notice-001, Admin-002) - 관리자는 탈퇴 불가라 CASCADE 없음
-- ---------------------------------------------------------------------
CREATE TABLE t_notice (
      no         NUMBER(5)
    , writer_id  VARCHAR2(20 CHAR)    NOT NULL
    , title      VARCHAR2(50 CHAR)    NOT NULL
    , content    VARCHAR2(1000 CHAR)  NOT NULL
    , reg_date   DATE                 DEFAULT SYSDATE NOT NULL
    , CONSTRAINT pk_t_notice PRIMARY KEY (no)
    , CONSTRAINT fk_t_notice_member FOREIGN KEY (writer_id)
          REFERENCES t_member (id)
);

CREATE SEQUENCE seq_t_notice_no NOCACHE;
