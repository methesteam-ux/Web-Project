package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.InputCheck;

/**
 * 레시피 목록·검색 - 메인 화면 (F-08, F-09, Recipe-001, Recipe-002, S-01)
 * GET /recipe/list.do?categoryNo=번호&keyword=검색어
 *
 * 작업순서
 * 1. 검색어 앞뒤 공백을 지운다. 50자를 넘으면 안내 문구를 담고 검색어를 비운다
 * 2. 카테고리 번호가 숫자가 아니거나 없는 번호면 전체(0)로 한다
 * 3. 레시피를 카테고리 이름, 작성자 이름, 좋아요 수와 함께 최신순으로 조회 (조건이 있으면 그 조건으로)
 * 4. 목록, 건수, 카테고리 목록, 검색 조건을 request 에 담아 forward
 */
public class RecipeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String errorMsg = null;

		String keyword = InputCheck.trim(request.getParameter("keyword"));
		if (InputCheck.length(keyword) > 50) {
			errorMsg = "검색어는 50자 이하로 입력하세요.";
			keyword = "";
		}

		CategoryService categoryService = new CategoryServiceImpl();
		Integer categoryNo = InputCheck.toInt(request.getParameter("categoryNo"));
		if (categoryNo == null || !categoryService.exists(categoryNo)) {
			categoryNo = 0;   // 전체
		}

		RecipeService recipeService = new RecipeServiceImpl();
		List<RecipeVO> recipeList = recipeService.getRecipeList(keyword, categoryNo);

		request.setAttribute("recipeList", recipeList);
		request.setAttribute("totalCount", recipeList.size());
		request.setAttribute("categoryList", categoryService.getCategoryList());
		request.setAttribute("keyword", keyword);
		request.setAttribute("categoryNo", categoryNo);
		request.setAttribute("searched", !keyword.isEmpty() || categoryNo != 0);
		request.setAttribute("errorMsg", errorMsg);

		return "/recipe/list.jsp";
	}

}
