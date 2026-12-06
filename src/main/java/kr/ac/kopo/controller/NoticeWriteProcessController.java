package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.AccessUtil;

/**
 * 공지 등록 처리 (F-21, Admin-002). POST /notice/writeProcess.do
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 요청마다 서버에서 확인한다
 * 2. 입력값 검사 (NoticeForm)
 * 3-1. 오류가 있으면 등록 폼에 다시 표시 (입력한 값은 남긴다)
 * 3-2. 작성자는 세션 아이디로 정해 INSERT, 알림 후 공지 목록
 */
public class NoticeWriteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needAdmin(request);
		if (denied != null) {
			return denied;
		}

		NoticeVO notice = NoticeForm.read(request);
		String errorMsg = NoticeForm.validate(notice);
		if (errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("notice", notice);
			return "/notice/writeForm.jsp";
		}

		notice.setWriterId(AccessUtil.getUser(request).getId());   // 작성자는 화면에서 받지 않는다

		NoticeService noticeService = new NoticeServiceImpl();
		noticeService.write(notice);

		return AccessUtil.alert(request, "공지가 등록되었습니다.", "/notice/list.do");
	}

}
