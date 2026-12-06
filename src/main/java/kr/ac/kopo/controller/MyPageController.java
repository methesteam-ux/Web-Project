package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;

/**
 * 마이페이지 (F-06, User-005, S-07). GET /mypage.do
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 세션의 아이디로 DB 에서 회원 정보를 다시 조회 (가입일 포함)
 * 3. (2단계 끝에 추가) 내가 쓴 레시피 목록
 */
public class MyPageController implements Controller {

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
			// 로그인 중에 회원 정보가 지워진 경우 (관리자 강제 탈퇴): 로그아웃시키고 로그인 화면으로
			request.getSession().invalidate();
			return AccessUtil.alert(request, "로그인이 필요한 기능입니다.", "/login.do");
		}

		request.setAttribute("member", member);
		return "/member/mypage.jsp";
	}

}
