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
 * 레시피 수정 처리 (F-12, Recipe-005). POST /recipe/updateProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 → 번호 확인 → 레시피가 있는지 → 작성자인지
 *    (화면에서 버튼을 숨겨도, 번호를 바꿔 보낼 수 있으므로 여기서 DB 의 작성자로 다시 확인한다)
 * 2. 입력값 검사 (등록과 같은 규칙, RecipeForm)
 * 3-1. 오류가 있으면 수정 폼에 다시 표시 (입력한 값은 모두 남긴다)
 * 3-2. UPDATE 후 알림, 그 레시피 상세로
 */
public class RecipeUpdateProcessController implements Controller {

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
		RecipeVO saved = recipeService.getRecipe(no);
		if (saved == null) {
			return AccessUtil.alert(request, "존재하지 않는 레시피입니다.", AccessUtil.MAIN_URL);
		}

		MemberVO userVO = AccessUtil.getUser(request);
		if (!saved.getWriterId().equals(userVO.getId())) {
			return AccessUtil.noPermission(request);
		}

		RecipeVO recipe = RecipeForm.read(request);
		recipe.setNo(no);
		recipe.setPhoto(saved.getPhoto());   // 수정 폼에 지금 사진을 다시 보여 줄 때 씀

		String errorMsg = RecipeForm.validate(recipe, request);
		if (errorMsg != null) {
			CategoryService categoryService = new CategoryServiceImpl();
			request.setAttribute("categoryList", categoryService.getCategoryList());
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("recipe", recipe);
			return "/recipe/updateForm.jsp";
		}

		recipeService.modify(recipe);

		return AccessUtil.alert(request, "레시피가 수정되었습니다.", "/recipe/detail.do?no=" + no);
	}

}
