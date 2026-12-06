# ERD

> 기준: [요구사항_명세.md](../1_요구사항/요구사항_명세.md) v1.6 (Data-001~005, File-003, 기능명세서 F-01~F-23)
> 2026-12-07 실제 DB(데이터 사전 `user_tab_columns`·`user_constraints`·`user_sequences`)와 대조함: 테이블 6개의 컬럼, 제약조건, 삭제 규칙이 이 문서와 같습니다.
> 컬럼의 자세한 타입과 제약조건은 [테이블_정의서.md](테이블_정의서.md), 실제 SQL은 [01_테이블생성.sql](../3_DB/01_테이블생성.sql)에 있습니다.
> Mermaid에서는 타입에 공백을 쓸 수 없어 `VARCHAR2(20)`처럼 적었습니다. 실제 SQL은 모두 `VARCHAR2(20 CHAR)`처럼 글자 수 단위입니다.

```mermaid
erDiagram
    t_member ||--o{ t_recipe : "작성한다"
    t_member ||--o{ t_comment : "작성한다"
    t_member ||--o{ t_like : "누른다"
    t_member ||--o{ t_notice : "작성한다(관리자)"
    t_category ||--o{ t_recipe : "분류한다"
    t_recipe ||--o{ t_comment : "가진다"
    t_recipe ||--o{ t_like : "받는다"

    t_member {
        VARCHAR2(20) id PK "아이디"
        VARCHAR2(64) password "비밀번호 SHA-256 해시"
        VARCHAR2(10) name "이름"
        CHAR(1) type "회원 구분 S 관리자, U 일반"
        DATE reg_date "가입일"
    }

    t_category {
        NUMBER(2) category_no PK "카테고리 번호"
        VARCHAR2(10) name UK "카테고리 이름"
    }

    t_recipe {
        NUMBER(7) no PK "레시피 번호 seq_t_recipe_no"
        NUMBER(2) category_no FK "카테고리 번호"
        VARCHAR2(20) writer_id FK "작성자 아이디"
        VARCHAR2(50) title "제목"
        VARCHAR2(100) summary "한 줄 소개 (선택)"
        NUMBER(3) cook_time "조리 시간(분) 1~600"
        VARCHAR2(500) ingredients "재료"
        VARCHAR2(1000) steps "조리 순서"
        VARCHAR2(100) photo "사진 저장 이름 (선택)"
        NUMBER(9) view_cnt "조회수"
        DATE reg_date "등록일"
    }

    t_comment {
        NUMBER(9) no PK "댓글 번호 seq_t_comment_no"
        NUMBER(7) recipe_no FK "레시피 번호"
        VARCHAR2(20) writer_id FK "작성자 아이디"
        VARCHAR2(300) content "내용"
        DATE reg_date "작성 일시"
    }

    t_like {
        NUMBER(7) recipe_no PK, FK "레시피 번호"
        VARCHAR2(20) member_id PK, FK "누른 회원 아이디"
        DATE reg_date "누른 일시"
    }

    t_notice {
        NUMBER(5) no PK "공지 번호 seq_t_notice_no"
        VARCHAR2(20) writer_id FK "작성자(관리자) 아이디"
        VARCHAR2(50) title "제목"
        VARCHAR2(1000) content "내용"
        DATE reg_date "등록일"
    }
```

## 관계와 삭제 규칙

| 부모 → 자식 | 연결 컬럼 | 관계 | 부모를 지우면 | 관련 ID |
|---|---|---|---|---|
| t_member → t_recipe | `writer_id` | 1 : N | 자식도 삭제 (`ON DELETE CASCADE`) | Data-002, F-20 |
| t_member → t_comment | `writer_id` | 1 : N | 자식도 삭제 | Data-002, F-20 |
| t_member → t_like | `member_id` | 1 : N | 자식도 삭제 | Data-002, F-20 |
| t_member → t_notice | `writer_id` | 1 : N | 막음 (관리자는 탈퇴시킬 수 없음) | Admin-001 |
| t_category → t_recipe | `category_no` | 1 : N | 막음 (카테고리는 지우지 않음) | Data-004 |
| t_recipe → t_comment | `recipe_no` | 1 : N | 자식도 삭제 | Data-002, F-13 |
| t_recipe → t_like | `recipe_no` | 1 : N | 자식도 삭제 | Data-002, F-13 |

회원을 지우면 그 회원의 레시피가 지워지고, 그 레시피에 다른 사람이 단 댓글·좋아요도 이어서 지워집니다 (Admin-001).

## 이렇게 나눈 이유

| 결정 | 이유 |
|---|---|
| 관리자를 따로 테이블로 두지 않고 `t_member.type`으로 구분 | 수업 예제와 같음 (`'S'` 관리자, `'U'` 일반). 로그인 처리 하나로 끝남 |
| 카테고리를 따로 테이블로 둠 | 선택 상자를 DB에서 읽어 만들고(Data-004), FK로 없는 번호 저장을 막음 |
| 좋아요를 따로 테이블로 두고 (레시피 번호, 회원 아이디)를 복합 기본키로 | 같은 사람이 같은 레시피에 두 번 저장할 수 없음 (Data-003). 취소는 행 삭제 |
| 좋아요 수는 저장하지 않음 | `COUNT`로 세어서 실제 행 수와 어긋나지 않게 함 (F-08) |
| 조회수는 `t_recipe.view_cnt` | 수업 예제 `t_board.view_cnt`와 같은 방식 |
| 재료·조리 순서는 컬럼 하나씩 | 여러 줄 텍스트로 받기로 결정 (Recipe-004) |
| 사진은 `t_recipe.photo` 컬럼 하나 | 사진은 1장. 저장 이름만 넣고 없으면 NULL (File-003) |
| 레시피와 공지를 다른 테이블로 | 입력 항목과 권한이 다르고 공지에는 조회수가 없음 |
