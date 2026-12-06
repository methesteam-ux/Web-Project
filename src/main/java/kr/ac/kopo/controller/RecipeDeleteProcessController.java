package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;
import kr.ac.kopo.util.PhotoUtil;

/**
 * 레시피 삭제 처리 (F-13, Recipe-005, Data-002, File-003). POST /recipe/deleteProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 → 번호 확인 → 레시피가 있는지 → 작성자 또는 관리자인지 (DB 의 작성자와 세션 아이디 비교)
 * 2. 레시피 DELETE (댓글·좋아요는 CASCADE 로 함께 삭제)
 * 3. 사진 파일 삭제 (사진 이름은 1 에서 읽어 둔 것. 지우지 못해도 삭제는 끝난 것으로 본다)
 * 4. 알림 후 레시피 목록
 */
public class RecipeDeleteProcessController implements Controller {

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

		// 삭제는 작성자와 관리자가 할 수 있다
		MemberVO userVO = AccessUtil.getUser(request);
		if (!recipe.getWriterId().equals(userVO.getId()) && !AccessUtil.isAdmin(userVO)) {
			return AccessUtil.noPermission(request);
		}

		recipeService.remove(no);
		PhotoUtil.delete(recipe.getPhoto(), request.getServletContext());   // 사진 파일은 DB 가 지우지 못하므로 직접 지운다

		return AccessUtil.alert(request, "레시피가 삭제되었습니다.", AccessUtil.MAIN_URL);
	}

}
