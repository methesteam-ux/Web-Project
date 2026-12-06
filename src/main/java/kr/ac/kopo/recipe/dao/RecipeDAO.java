package kr.ac.kopo.recipe.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;

public interface RecipeDAO {

	/** 레시피 전체 (번호 내림차순 = 최신순) */
	List<RecipeVO> selectAll() throws SQLException;
}
