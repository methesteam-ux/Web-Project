package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.like.service.LikeService;
import kr.ac.kopo.like.service.LikeServiceImpl;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 좋아요·좋아요 취소 처리 (F-16, Like-001, Data-003). POST /like/toggleProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 레시피 번호 확인, 레시피가 있는지 (없으면 레시피 목록으로)
 * 3. (레시피 번호, 세션 아이디)로 좋아요가 있으면 취소, 없으면 저장
 * 4. 그 레시피 상세로 redirect (화면 전체를 새로 그려 좋아요 수와 버튼 글자가 바뀐다. Ajax 는 쓰지 않는다)
 */
public class LikeToggleProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		Integer recipeNo = InputCheck.toInt(request.getParameter("recipeNo"));
		RecipeService recipeService = new RecipeServiceImpl();
		if (recipeNo == null || recipeService.getRecipe(recipeNo) == null) {
			return AccessUtil.alert(request, "존재하지 않는 레시피입니다.", AccessUtil.MAIN_URL);
		}

		LikeService likeService = new LikeServiceImpl();
		likeService.toggle(recipeNo, AccessUtil.getUser(request).getId());   // 누가 눌렀는지는 세션 아이디로 정한다

		return "redirect:/recipe/detail.do?no=" + recipeNo;
	}

}
