package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 댓글 등록 처리 (F-14, Cmt-001). POST /comment/writeProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 레시피 번호 확인, 레시피가 있는지 (없으면 레시피 목록으로)
 * 3. 내용 검사: 1~300자 (오류면 alert 후 그 레시피 상세로)
 * 4. 작성자는 세션 아이디로 정해 INSERT
 * 5. 알림 없이 그 레시피 상세로 redirect (새 댓글은 목록 맨 아래)
 */
public class CommentWriteProcessController implements Controller {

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

		String detailUrl = "/recipe/detail.do?no=" + recipeNo;

		String content = InputCheck.text(request.getParameter("content"));
		if (content.isEmpty()) {
			return AccessUtil.alert(request, "댓글 내용을 입력하세요.", detailUrl);
		}
		if (InputCheck.length(content) > 300) {
			return AccessUtil.alert(request, "댓글은 300자 이하로 입력하세요.", detailUrl);
		}

		CommentVO comment = new CommentVO();
		comment.setRecipeNo(recipeNo);
		comment.setWriterId(AccessUtil.getUser(request).getId());   // 작성자는 화면에서 받지 않는다
		comment.setContent(content);

		CommentService commentService = new CommentServiceImpl();
		commentService.write(comment);

		return "redirect:" + detailUrl;
	}

}
