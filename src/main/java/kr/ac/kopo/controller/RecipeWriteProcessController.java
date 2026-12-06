package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;

/**
 * 레시피 등록 처리 (F-11, Recipe-004). POST /recipe/writeProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 입력값을 읽어 Recipe-004 표 순서대로 검사 (카테고리는 DB 에 있는 번호인지 확인)
 * 3-1. 오류가 있으면 등록 폼에 다시 표시 (입력한 값은 모두 남긴다)
 * 3-2. 작성자는 세션 아이디로 정해 저장하고, 알림 후 레시피 목록
 */
public class RecipeWriteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		RecipeVO recipe = RecipeForm.read(request);
		String errorMsg = RecipeForm.validate(recipe, request);

		if (errorMsg != null) {
			CategoryService categoryService = new CategoryServiceImpl();
			request.setAttribute("categoryList", categoryService.getCategoryList());
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("recipe", recipe);
			return "/recipe/writeForm.jsp";
		}

		// 작성자는 화면에서 받지 않고 세션 아이디로 정한다
		recipe.setWriterId(AccessUtil.getUser(request).getId());

		RecipeService recipeService = new RecipeServiceImpl();
		recipeService.write(recipe);

		return AccessUtil.alert(request, "레시피가 등록되었습니다.", AccessUtil.MAIN_URL);
	}

}
