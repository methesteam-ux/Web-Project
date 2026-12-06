package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.AccessUtil;

/**
 * 공지 등록 폼 (F-21, Admin-002, S-11). GET /notice/write.do
 * 관리자만. 화면을 열 때도 관리자인지 서버에서 확인한다.
 */
public class NoticeWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		return "/notice/writeForm.jsp";
	}

}
