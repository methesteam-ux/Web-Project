package kr.ac.kopo.framework;

import java.util.HashMap;
import java.util.Map;

import kr.ac.kopo.controller.AdminMemberDeleteProcessController;
import kr.ac.kopo.controller.AdminMemberListController;
import kr.ac.kopo.controller.CommentDeleteProcessController;
import kr.ac.kopo.controller.CommentWriteProcessController;
import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.controller.JoinController;
import kr.ac.kopo.controller.JoinProcessController;
import kr.ac.kopo.controller.LikeToggleProcessController;
import kr.ac.kopo.controller.LoginController;
import kr.ac.kopo.controller.LoginProcessController;
import kr.ac.kopo.controller.LogoutController;
import kr.ac.kopo.controller.MyInfoUpdateController;
import kr.ac.kopo.controller.MyInfoUpdateProcessController;
import kr.ac.kopo.controller.MyPageController;
import kr.ac.kopo.controller.NoticeDeleteProcessController;
import kr.ac.kopo.controller.NoticeDetailController;
import kr.ac.kopo.controller.NoticeListController;
import kr.ac.kopo.controller.NoticeUpdateController;
import kr.ac.kopo.controller.NoticeUpdateProcessController;
import kr.ac.kopo.controller.NoticeWriteController;
import kr.ac.kopo.controller.NoticeWriteProcessController;
import kr.ac.kopo.controller.RecipeDeleteProcessController;
import kr.ac.kopo.controller.RecipeDetailController;
import kr.ac.kopo.controller.RecipeListController;
import kr.ac.kopo.controller.RecipeUpdateController;
import kr.ac.kopo.controller.RecipeUpdateProcessController;
import kr.ac.kopo.controller.RecipeWriteController;
import kr.ac.kopo.controller.RecipeWriteProcessController;

/**
 * 요청 주소와 컨트롤러를 짝지어 둔다. (수업 예제 구조)
 * 주소 목록은 프로젝트URI정보.txt 와 같게 유지한다.
 */
public class HandlerMapping {

	private Map<String, Controller> mappings;

	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();

		// 회원
		mappings.put("/join.do", new JoinController());
		mappings.put("/joinProcess.do", new JoinProcessController());
		mappings.put("/login.do", new LoginController());
		mappings.put("/loginProcess.do", new LoginProcessController());
		mappings.put("/logout.do", new LogoutController());
		mappings.put("/mypage.do", new MyPageController());
		mappings.put("/myInfoUpdate.do", new MyInfoUpdateController());
		mappings.put("/myInfoUpdateProcess.do", new MyInfoUpdateProcessController());

		// 레시피
		mappings.put("/recipe/list.do", new RecipeListController());
		mappings.put("/recipe/detail.do", new RecipeDetailController());
		mappings.put("/recipe/write.do", new RecipeWriteController());
		mappings.put("/recipe/writeProcess.do", new RecipeWriteProcessController());
		mappings.put("/recipe/update.do", new RecipeUpdateController());
		mappings.put("/recipe/updateProcess.do", new RecipeUpdateProcessController());
		mappings.put("/recipe/deleteProcess.do", new RecipeDeleteProcessController());

		// 댓글
		mappings.put("/comment/writeProcess.do", new CommentWriteProcessController());
		mappings.put("/comment/deleteProcess.do", new CommentDeleteProcessController());

		// 좋아요
		mappings.put("/like/toggleProcess.do", new LikeToggleProcessController());

		// 공지
		mappings.put("/notice/list.do", new NoticeListController());
		mappings.put("/notice/detail.do", new NoticeDetailController());
		mappings.put("/notice/write.do", new NoticeWriteController());
		mappings.put("/notice/writeProcess.do", new NoticeWriteProcessController());
		mappings.put("/notice/update.do", new NoticeUpdateController());
		mappings.put("/notice/updateProcess.do", new NoticeUpdateProcessController());
		mappings.put("/notice/deleteProcess.do", new NoticeDeleteProcessController());

		// 관리자
		mappings.put("/admin/memberList.do", new AdminMemberListController());
		mappings.put("/admin/memberDeleteProcess.do", new AdminMemberDeleteProcessController());
	}

	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
