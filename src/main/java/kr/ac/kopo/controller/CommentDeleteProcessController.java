package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 댓글 삭제 처리 (F-15, Cmt-002). POST /comment/deleteProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 댓글 번호로 댓글 조회 (없으면 "존재하지 않는 댓글입니다.")
 * 3. 댓글 작성자 또는 관리자인지 (DB 의 작성자와 세션 아이디 비교, 아니면 "권한이 없습니다.")
 * 4. DELETE 후 알림 없이 그 레시피 상세로 redirect
 *    돌아갈 레시피 번호는 화면 값이 아니라 DB 에서 읽은 댓글의 레시피 번호를 쓴다
 */
public class CommentDeleteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		CommentService commentService = new CommentServiceImpl();

		Integer commentNo = InputCheck.toInt(request.getParameter("commentNo"));
		CommentVO comment = (commentNo == null) ? null : commentService.getComment(commentNo);
		if (comment == null) {
			// 이미 지워진 댓글: 화면에서 보낸 레시피 번호로 돌아간다 (번호도 잘못됐으면 메인)
			Integer recipeNo = InputCheck.toInt(request.getParameter("recipeNo"));
			String backUrl = (recipeNo == null) ? AccessUtil.MAIN_URL : "/recipe/detail.do?no=" + recipeNo;
			return AccessUtil.alert(request, "존재하지 않는 댓글입니다.", backUrl);
		}

		String detailUrl = "/recipe/detail.do?no=" + comment.getRecipeNo();

		// 삭제는 댓글 작성자와 관리자가 할 수 있다
		MemberVO userVO = AccessUtil.getUser(request);
		if (!comment.getWriterId().equals(userVO.getId()) && !AccessUtil.isAdmin(userVO)) {
			return AccessUtil.alert(request, "권한이 없습니다.", detailUrl);
		}

		commentService.remove(comment.getNo());

		return "redirect:" + detailUrl;
	}

}
