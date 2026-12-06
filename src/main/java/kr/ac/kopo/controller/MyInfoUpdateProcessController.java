package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 내 정보 수정 처리 (F-07, User-006, Sec-006). POST /myInfoUpdateProcess.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05). 바꿀 회원은 화면에서 보낸 값이 아니라 세션의 아이디로 정한다
 * 2. 현재 비밀번호 빈 값 → 현재 비밀번호 확인(해시해서 DB 값과 비교) → 이름 → 새 비밀번호 형식 → 새 비밀번호 확인 순서로 검사
 *    (새 비밀번호를 비워 두면 비밀번호는 바꾸지 않는다)
 * 3-1. 오류가 있으면 수정 폼에 다시 표시 (이름 유지, 비밀번호 칸은 모두 비움)
 * 3-2. 이름(과 새 비밀번호 해시)을 UPDATE 하고, 세션 userVO 의 이름도 바꾼 뒤 알림 후 마이페이지
 */
public class MyInfoUpdateProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		MemberVO userVO = AccessUtil.getUser(request);

		String currentPassword  = InputCheck.value(request.getParameter("currentPassword"));
		String name             = InputCheck.trim(request.getParameter("name"));
		String newPassword      = InputCheck.value(request.getParameter("newPassword"));
		String newPasswordCheck = InputCheck.value(request.getParameter("newPasswordCheck"));

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(userVO.getId());

		if (member == null) {
			// 로그인 중에 회원 정보가 지워진 경우: 로그아웃시키고 로그인 화면으로
			request.getSession().invalidate();
			return AccessUtil.alert(request, "로그인이 필요한 기능입니다.", "/login.do");
		}

		String errorMsg = null;
		if (currentPassword.isEmpty()) {
			errorMsg = "현재 비밀번호를 입력하세요.";
		} else if (!memberService.checkPassword(userVO.getId(), currentPassword)) {
			errorMsg = "현재 비밀번호가 올바르지 않습니다.";
		} else if (!InputCheck.isValidName(name)) {
			errorMsg = "이름은 2~10자로 입력하세요.";
		} else if (!newPassword.isEmpty() && !InputCheck.isValidPassword(newPassword)) {
			errorMsg = "비밀번호는 영문과 숫자를 섞어 8~20자로 입력하세요.";
		} else if (!newPassword.isEmpty() && !newPassword.equals(newPasswordCheck)) {
			errorMsg = "새 비밀번호 확인이 일치하지 않습니다.";
		}

		if (errorMsg != null) {
			// 아이디·회원 구분은 DB 값, 이름은 입력했던 값으로 다시 보여 준다
			member.setName(name);
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("member", member);
			return "/member/myInfoUpdateForm.jsp";
		}

		memberService.updateMyInfo(userVO.getId(), name, newPassword.isEmpty() ? null : newPassword);

		// 상단 메뉴의 이름에 바로 반영
		userVO.setName(name);
		request.getSession().setAttribute("userVO", userVO);

		return AccessUtil.alert(request, "회원 정보가 수정되었습니다.", "/mypage.do");
	}

}
