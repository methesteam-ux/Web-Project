package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.util.AccessUtil;

/**
 * 로그아웃 (F-03, User-002). GET /logout.do
 * 수업 예제처럼 링크(GET)로 한다 (Sec-005 의 예외).
 */
public class LogoutController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 로그인하지 않았으면 아무 일 없이 메인으로 (세션이 끝난 뒤 눌러도 오류가 나지 않게)
		if (AccessUtil.getUser(request) == null) {
			return "redirect:" + AccessUtil.MAIN_URL;
		}

		// 세션 끝내기
		HttpSession session = request.getSession();
		session.invalidate();

		return AccessUtil.alert(request, "로그아웃되었습니다.", AccessUtil.MAIN_URL);
	}

}
