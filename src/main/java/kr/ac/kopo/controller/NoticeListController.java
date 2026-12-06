package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;

/**
 * 공지 목록 (F-17, Notice-001, S-09). GET /notice/list.do
 * 누구나 볼 수 있다. 최근 공지가 위.
 */
public class NoticeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		NoticeService noticeService = new NoticeServiceImpl();
		request.setAttribute("noticeList", noticeService.getNoticeList());

		return "/notice/list.jsp";
	}

}
