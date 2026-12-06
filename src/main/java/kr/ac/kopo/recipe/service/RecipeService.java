package kr.ac.kopo.recipe.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;

public interface RecipeService {

	/** 레시피 전체 (최신순) */
	List<RecipeVO> getRecipeList() throws SQLException;
}
