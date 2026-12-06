-- =====================================================================
-- 02_샘플데이터.sql : 처음부터 있어야 하는 데이터 (Data-004, Data-005)
-- ---------------------------------------------------------------------
-- 실행 계정 : myproj (FREEPDB1)
-- 01_테이블생성.sql 을 실행한 바로 뒤에 실행합니다.
--   (01 없이 두 번 실행하면 기본키 중복 오류가 납니다)
-- 넣는 것   : 카테고리 7개, 관리자 계정 1명
-- 넣지 않는 것 : 일반 회원, 레시피, 댓글, 좋아요, 공지 (시연 때 화면에서 만듦)
-- 관리자 비밀번호는 SHA-256 해시값입니다. 평문은 docs/진행현황.md 에 있습니다.
-- =====================================================================

-- 1. 카테고리 (Data-004)
INSERT INTO t_category (category_no, name) VALUES (1, '한식');
INSERT INTO t_category (category_no, name) VALUES (2, '양식');
INSERT INTO t_category (category_no, name) VALUES (3, '중식');
INSERT INTO t_category (category_no, name) VALUES (4, '일식');
INSERT INTO t_category (category_no, name) VALUES (5, '분식');
INSERT INTO t_category (category_no, name) VALUES (6, '디저트');
INSERT INTO t_category (category_no, name) VALUES (7, '기타');

-- 2. 관리자 계정 (Data-005) - 가입 화면으로는 관리자를 만들 수 없음
INSERT INTO t_member (id, password, name, type)
VALUES ('admin', 'ac9689e2272427085e35b9d3e3e8bed88cb3434828b43b86fc0596cad4c6e270', '관리자', 'S');

COMMIT;
