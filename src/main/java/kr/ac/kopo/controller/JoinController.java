package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.AccessUtil;

/**
 * 회원가입 화면 (F-01, S-05). GET /join.do
 */
public class JoinController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 이미 로그인했으면 메인으로 (User-004 ④)
		if (AccessUtil.getUser(request) != null) {
			return "redirect:" + AccessUtil.MAIN_URL;
		}

		return "/member/joinForm.jsp";
	}

}
