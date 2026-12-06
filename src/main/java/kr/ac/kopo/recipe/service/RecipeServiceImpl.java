package kr.ac.kopo.recipe.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.dao.RecipeDAO;
import kr.ac.kopo.recipe.dao.RecipeDAOImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;

public class RecipeServiceImpl implements RecipeService {

	private RecipeDAO recipeDAO = new RecipeDAOImpl();

	@Override
	public List<RecipeVO> getRecipeList() throws SQLException {
		return recipeDAO.selectAll();
	}
}
