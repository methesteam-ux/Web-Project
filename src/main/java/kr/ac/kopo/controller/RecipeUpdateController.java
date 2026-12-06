package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 레시피 수정 화면 (F-12, S-04). GET /recipe/update.do?no=번호
 *
 * 작업순서
 * 1. 로그인 검사 → 번호 확인 → 레시피가 있는지 → 작성자인지 (DB 의 작성자와 세션 아이디 비교. 관리자도 남의 글은 안 됨)
 * 2. 지금 저장된 값을 폼에 채워 보여 준다
 */
public class RecipeUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		Integer no = InputCheck.toInt(request.getParameter("no"));
		if (no == null) {
			return AccessUtil.alert(request, "잘못된 요청입니다.", AccessUtil.MAIN_URL);
		}

		RecipeService recipeService = new RecipeServiceImpl();
		RecipeVO recipe = recipeService.getRecipe(no);
		if (recipe == null) {
			return AccessUtil.alert(request, "존재하지 않는 레시피입니다.", AccessUtil.MAIN_URL);
		}

		MemberVO userVO = AccessUtil.getUser(request);
		if (!recipe.getWriterId().equals(userVO.getId())) {
			return AccessUtil.noPermission(request);
		}

		CategoryService categoryService = new CategoryServiceImpl();
		request.setAttribute("categoryList", categoryService.getCategoryList());
		request.setAttribute("recipe", recipe);

		return "/recipe/updateForm.jsp";
	}

}
