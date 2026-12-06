package kr.ac.kopo.recipe.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.dao.RecipeDAO;
import kr.ac.kopo.recipe.dao.RecipeDAOImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;

public class RecipeServiceImpl implements RecipeService {

	private RecipeDAO recipeDAO = new RecipeDAOImpl();

	@Override
	public List<RecipeVO> getRecipeList(String keyword, int categoryNo) throws SQLException {
		return recipeDAO.selectList(keyword, categoryNo);
	}

	@Override
	public List<RecipeVO> getMyRecipeList(String writerId) throws SQLException {
		return recipeDAO.selectByWriter(writerId);
	}

	@Override
	public List<String> getPhotoListByWriter(String writerId) throws SQLException {
		return recipeDAO.selectPhotosByWriter(writerId);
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

	@Override
	public void modify(RecipeVO recipe) throws SQLException {
		recipeDAO.update(recipe);
	}

	@Override
	public void remove(int no) throws SQLException {
		recipeDAO.delete(no);
	}
}
