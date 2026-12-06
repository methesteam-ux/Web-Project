package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.util.AccessUtil;

/**
 * 회원 목록 - 회원 관리 (F-19, Admin-001, S-13). GET /admin/memberList.do
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 요청마다 서버에서 확인한다 (비회원 ①, 일반 회원 ③)
 * 2. 전체 회원을 가입일 내림차순으로 조회 (비밀번호 열은 읽지 않음)
 */
public class AdminMemberListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		MemberService memberService = new MemberServiceImpl();
		request.setAttribute("memberList", memberService.getMemberList());

		return "/admin/memberList.jsp";
	}

}
