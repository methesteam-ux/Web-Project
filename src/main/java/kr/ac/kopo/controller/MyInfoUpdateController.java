package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;

/**
 * 내 정보 수정 화면 (F-07, S-08). GET /myInfoUpdate.do
 */
public class MyInfoUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		MemberVO userVO = AccessUtil.getUser(request);

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMember(userVO.getId());

		if (member == null) {
			// 로그인 중에 회원 정보가 지워진 경우: 로그아웃시키고 로그인 화면으로
			request.getSession().invalidate();
			return AccessUtil.alert(request, "로그인이 필요한 기능입니다.", "/login.do");
		}

		request.setAttribute("member", member);
		return "/member/myInfoUpdateForm.jsp";
	}

}
