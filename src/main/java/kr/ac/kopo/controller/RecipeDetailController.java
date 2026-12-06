package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.like.service.LikeService;
import kr.ac.kopo.like.service.LikeServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 레시피 상세 (F-10, Recipe-003, S-02). GET /recipe/detail.do?no=번호
 *
 * 작업순서
 * 1. 번호를 숫자로 바꾼다 (없거나 숫자가 아니면 "잘못된 요청입니다.")
 * 2. 조회수를 1 올리고 레시피를 조회한다 (없으면 "존재하지 않는 레시피입니다.")
 * 3. 댓글 목록 (먼저 쓴 순서), 로그인했으면 내가 좋아요했는지 (버튼 글자)
 * 4. request 에 담아 forward
 */
public class RecipeDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		Integer no = InputCheck.toInt(request.getParameter("no"));
		if (no == null) {
			return AccessUtil.alert(request, "잘못된 요청입니다.", AccessUtil.MAIN_URL);
		}

		RecipeService recipeService = new RecipeServiceImpl();
		RecipeVO recipe = recipeService.viewRecipe(no);
		if (recipe == null) {
			return AccessUtil.alert(request, "존재하지 않는 레시피입니다.", AccessUtil.MAIN_URL);
		}

		CommentService commentService = new CommentServiceImpl();

		request.setAttribute("recipe", recipe);
		request.setAttribute("commentList", commentService.getCommentList(no));

		MemberVO userVO = AccessUtil.getUser(request);
		if (userVO != null) {
			LikeService likeService = new LikeServiceImpl();
			request.setAttribute("liked", likeService.isLiked(no, userVO.getId()));
		}
		return "/recipe/detail.jsp";
	}

}
