package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.InputCheck;
import kr.ac.kopo.util.PhotoUtil;

/**
 * 레시피 등록·수정 폼의 입력값 읽기와 검사 (Recipe-004, Recipe-005).
 * 등록(F-11)과 수정(F-12)이 같은 규칙을 쓰므로 한곳에 모았다. (컨트롤러가 아니라 도우미 클래스)
 */
public class RecipeForm {

	/**
	 * 폼 입력값을 RecipeVO 로 읽는다. 글은 앞뒤 공백을 지우고 줄바꿈을 맞춘다.
	 * 조리 시간은 숫자가 아닐 수도 있어서, 입력한 글자 그대로 request 의 cookTimeText 에도 담는다 (폼에 다시 보여 줄 때 씀).
	 */
	public static RecipeVO read(HttpServletRequest request) {

		Integer categoryNo = InputCheck.toInt(request.getParameter("categoryNo"));
		Integer cookTime   = InputCheck.toInt(request.getParameter("cookTime"));
		String summary     = InputCheck.text(request.getParameter("summary"));

		RecipeVO recipe = new RecipeVO();
		recipe.setCategoryNo(categoryNo == null ? 0 : categoryNo);
		recipe.setTitle(InputCheck.text(request.getParameter("title")));
		recipe.setSummary(summary.isEmpty() ? null : summary);
		recipe.setCookTime(cookTime == null ? 0 : cookTime);
		recipe.setIngredients(InputCheck.text(request.getParameter("ingredients")));
		recipe.setSteps(InputCheck.text(request.getParameter("steps")));

		request.setAttribute("cookTimeText", InputCheck.trim(request.getParameter("cookTime")));
		return recipe;
	}

	/**
	 * Recipe-004 표 순서대로 검사해서 첫 번째 오류 문구를 돌려준다. 오류가 없으면 null.
	 * 사진(photo)은 표의 맨 끝이라 마지막에 검사한다. 고르지 않았으면 null 을 넘겨도 된다.
	 */
	public static String validate(RecipeVO recipe, Part photo, HttpServletRequest request) throws Exception {

		CategoryService categoryService = new CategoryServiceImpl();
		String cookTimeText = (String) request.getAttribute("cookTimeText");

		if (!categoryService.exists(recipe.getCategoryNo())) {
			return "카테고리를 선택하세요.";
		}
		if (recipe.getTitle().isEmpty()) {
			return "제목을 입력하세요.";
		}
		if (InputCheck.length(recipe.getTitle()) > 50) {
			return "제목은 50자 이하로 입력하세요.";
		}
		if (recipe.getSummary() != null && InputCheck.length(recipe.getSummary()) > 100) {
			return "한 줄 소개는 100자 이하로 입력하세요.";
		}
		if (!cookTimeText.matches("[0-9]{1,3}") || recipe.getCookTime() < 1 || recipe.getCookTime() > 600) {
			return "조리 시간은 1~600 사이의 숫자(분)로 입력하세요.";
		}
		if (recipe.getIngredients().isEmpty()) {
			return "재료를 입력하세요.";
		}
		if (InputCheck.length(recipe.getIngredients()) > 500) {
			return "재료는 500자 이하로 입력하세요.";
		}
		if (recipe.getSteps().isEmpty()) {
			return "조리 순서를 입력하세요.";
		}
		if (InputCheck.length(recipe.getSteps()) > 1000) {
			return "조리 순서는 1000자 이하로 입력하세요.";
		}
		return PhotoUtil.check(photo);
	}
}
