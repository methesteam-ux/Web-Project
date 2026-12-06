package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;
import kr.ac.kopo.util.PhotoUtil;

/**
 * 회원 강제 탈퇴 처리 (F-20, Admin-001, Data-002, File-003). POST /admin/memberDeleteProcess.do
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 요청마다 서버에서 확인한다
 * 2. 대상 회원 조회. 없으면 "존재하지 않는 회원입니다.", 관리자면 "관리자 계정은 탈퇴시킬 수 없습니다."
 * 3. 그 회원이 쓴 레시피들의 사진 저장 이름을 읽어 둔다 (회원을 지우면 레시피도 지워져 읽을 수 없으므로 먼저)
 * 4. 회원 DELETE (레시피·댓글·좋아요는 CASCADE 로 함께 삭제)
 * 5. 읽어 둔 사진 파일을 지운다 (지우지 못해도 탈퇴는 끝난 것으로 본다)
 * 6. 알림 후 회원 목록
 */
public class AdminMemberDeleteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		String listUrl = "/admin/memberList.do";
		String id = InputCheck.trim(request.getParameter("id"));

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = id.isEmpty() ? null : memberService.getMember(id);
		if (member == null) {
			return AccessUtil.alert(request, "존재하지 않는 회원입니다.", listUrl);
		}
		if (AccessUtil.isAdmin(member)) {
			return AccessUtil.alert(request, "관리자 계정은 탈퇴시킬 수 없습니다.", listUrl);
		}

		RecipeService recipeService = new RecipeServiceImpl();
		List<String> photoList = recipeService.getPhotoListByWriter(id);

		memberService.removeMember(id);

		ServletContext context = request.getServletContext();
		for (String photo : photoList) {
			PhotoUtil.delete(photo, context);
		}

		return AccessUtil.alert(request, "회원을 탈퇴 처리했습니다.", listUrl);
	}

}
