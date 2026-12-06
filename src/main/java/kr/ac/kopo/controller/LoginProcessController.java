package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 로그인 처리 (F-02, User-002, Sec-006). POST /loginProcess.do
 *
 * 작업순서
 * 1. 로그인 상태면 메인으로
 * 2. 사용자가 입력한 id, password 추출 후 빈 값 검사
 * 3. 비밀번호를 해시해서 DB(t_member)에 id, password 가 맞는 회원이 있는지 조회
 * 4-1. 없으면 로그인 폼에 오류 문구 (아이디·비밀번호 중 무엇이 틀렸는지는 알려 주지 않는다. 아이디는 유지)
 * 4-2. 있으면 세션에 userVO 로 등록 (비밀번호 없음) 후 메인으로 redirect
 */
public class LoginProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		if (AccessUtil.getUser(request) != null) {
			return "redirect:" + AccessUtil.MAIN_URL;
		}

		String id       = InputCheck.trim(request.getParameter("id"));
		String password = InputCheck.value(request.getParameter("password"));

		String errorMsg = null;
		MemberVO userVO = null;

		if (id.isEmpty() || password.isEmpty()) {
			errorMsg = "아이디와 비밀번호를 입력하세요.";
		} else {
			MemberService memberService = new MemberServiceImpl();
			userVO = memberService.login(id, password);
			if (userVO == null) {
				errorMsg = "아이디 또는 비밀번호가 올바르지 않습니다.";
			}
		}

		if (errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("loginId", id);
			return "/member/loginForm.jsp";
		}

		// 세션 등록
		HttpSession session = request.getSession();
		session.setAttribute("userVO", userVO);

		return "redirect:" + AccessUtil.MAIN_URL;
	}

}
