package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 공지 삭제 처리 (F-23, Admin-002). POST /notice/deleteProcess.do
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 요청마다 서버에서 확인한다
 * 2. 번호 확인, 공지가 있는지 (없으면 "존재하지 않는 공지입니다." → 공지 목록)
 * 3. DELETE 후 알림, 공지 목록으로
 */
public class NoticeDeleteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		Integer no = InputCheck.toInt(request.getParameter("no"));

		NoticeService noticeService = new NoticeServiceImpl();
		if (no == null || noticeService.getNotice(no) == null) {
			return AccessUtil.alert(request, "존재하지 않는 공지입니다.", "/notice/list.do");
		}

		noticeService.remove(no);

		return AccessUtil.alert(request, "공지가 삭제되었습니다.", "/notice/list.do");
	}

}
