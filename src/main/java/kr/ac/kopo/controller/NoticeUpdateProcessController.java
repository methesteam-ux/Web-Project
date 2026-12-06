package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 공지 수정 처리 (F-22, Admin-002). POST /notice/updateProcess.do
 *
 * 작업순서
 * 1. 관리자 검사 (F-05) - 요청마다 서버에서 확인한다
 * 2. 번호 확인, 공지가 있는지
 * 3. 입력값 검사 (등록과 같은 규칙, NoticeForm)
 * 4-1. 오류가 있으면 수정 폼에 다시 표시 (입력한 값은 남긴다)
 * 4-2. UPDATE 후 알림, 그 공지 상세로
 */
public class NoticeUpdateProcessController implements Controller {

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

		NoticeVO notice = NoticeForm.read(request);
		notice.setNo(no);

		String errorMsg = NoticeForm.validate(notice);
		if (errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("notice", notice);
			return "/notice/updateForm.jsp";
		}

		noticeService.modify(notice);

		return AccessUtil.alert(request, "공지가 수정되었습니다.", "/notice/detail.do?no=" + no);
	}

}
