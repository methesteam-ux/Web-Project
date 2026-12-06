package kr.ac.kopo.recipe.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;

public interface RecipeDAO {

	/**
	 * 레시피 목록 (번호 내림차순 = 최신순)
	 * keyword 가 "" 이 아니면 제목에 들어 있는 것만(대소문자 무시), categoryNo 가 0 이 아니면 그 카테고리만
	 */
	List<RecipeVO> selectList(String keyword, int categoryNo) throws SQLException;

	/** 한 회원이 쓴 레시피 목록 (최신순, 마이페이지) */
	List<RecipeVO> selectByWriter(String writerId) throws SQLException;

	/** 한 회원이 쓴 레시피들의 사진 저장 이름 (사진이 있는 것만). 회원 강제 탈퇴 때 파일을 지우려고 읽는다 */
	List<String> selectPhotosByWriter(String writerId) throws SQLException;

	/** 번호로 레시피 한 개. 없으면 null */
	RecipeVO selectByNo(int no) throws SQLException;

	/** 조회수 +1. 바뀐 행 수(없는 번호면 0) */
	int increaseViewCnt(int no) throws SQLException;

	/** 레시피 저장 (번호는 시퀀스, 조회수 0) */
	void insert(RecipeVO recipe) throws SQLException;

	/** 레시피 수정 (작성자·조회수·등록일은 그대로. 사진은 photo 가 null 이 아니면 바꾸고, null 이면 그대로) */
	void update(RecipeVO recipe) throws SQLException;

	/** 레시피 삭제 (댓글·좋아요는 ON DELETE CASCADE 로 함께 지워진다) */
	void delete(int no) throws SQLException;
}
