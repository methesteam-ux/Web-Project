package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 공지 수정 폼 (F-22, Admin-002, S-12). GET /notice/update.do?no=번호
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 화면을 열 때도 서버에서 확인한다
 * 2. 번호 확인, 공지가 있는지 (없으면 "존재하지 않는 공지입니다." → 공지 목록)
 * 3. 지금 값을 채운 수정 폼 (다른 관리자가 쓴 공지도 고칠 수 있다)
 */
public class NoticeUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		Integer no = InputCheck.toInt(request.getParameter("no"));

		NoticeService noticeService = new NoticeServiceImpl();
		NoticeVO notice = (no == null) ? null : noticeService.getNotice(no);
		if (notice == null) {
			return AccessUtil.alert(request, "존재하지 않는 공지입니다.", "/notice/list.do");
		}

		request.setAttribute("notice", notice);
		return "/notice/updateForm.jsp";
	}

}
