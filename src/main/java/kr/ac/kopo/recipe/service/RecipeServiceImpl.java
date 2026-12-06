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

	@Override
	public RecipeVO viewRecipe(int no) throws SQLException {
		if (recipeDAO.increaseViewCnt(no) == 0) {
			return null;
		}
		return recipeDAO.selectByNo(no);
	}

	@Override
	public RecipeVO getRecipe(int no) throws SQLException {
		return recipeDAO.selectByNo(no);
	}

	@Override
	public void write(RecipeVO recipe) throws SQLException {
		recipeDAO.insert(recipe);
	}
}
