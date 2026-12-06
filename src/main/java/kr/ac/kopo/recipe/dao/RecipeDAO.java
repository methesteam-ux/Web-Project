package kr.ac.kopo.recipe.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;

public interface RecipeDAO {

	/** 레시피 전체 (번호 내림차순 = 최신순) */
	List<RecipeVO> selectAll() throws SQLException;

	/** 번호로 레시피 한 개. 없으면 null */
	RecipeVO selectByNo(int no) throws SQLException;

	/** 조회수 +1. 바뀐 행 수(없는 번호면 0) */
	int increaseViewCnt(int no) throws SQLException;

	/** 레시피 저장 (번호는 시퀀스, 조회수 0) */
	void insert(RecipeVO recipe) throws SQLException;
}
