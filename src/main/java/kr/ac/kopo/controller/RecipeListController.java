package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;

/**
 * 레시피 목록 - 메인 화면 (F-08, Recipe-001, S-01). GET /recipe/list.do
 *
 * 작업순서
 * 1. 레시피를 카테고리 이름, 작성자 이름, 좋아요 수와 함께 최신순으로 조회
 * 2. 목록과 건수를 request 에 담아 forward
 */
public class RecipeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		RecipeService recipeService = new RecipeServiceImpl();
		List<RecipeVO> recipeList = recipeService.getRecipeList();

		request.setAttribute("recipeList", recipeList);
		request.setAttribute("totalCount", recipeList.size());

		return "/recipe/list.jsp";
	}

}
