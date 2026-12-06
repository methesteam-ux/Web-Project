package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.AccessUtil;

/**
 * 로그인 화면 (F-02, S-06). GET /login.do
 */
public class LoginController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 이미 로그인했으면 메인으로 (User-004 ④)
		if (AccessUtil.getUser(request) != null) {
			return "redirect:" + AccessUtil.MAIN_URL;
		}

		return "/member/loginForm.jsp";
	}

}
