package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 공지 상세 (F-18, Notice-001, S-10). GET /notice/detail.do?no=번호
 *
 * 작업순서
 * 1. 번호를 숫자로 바꾼다
 * 2. 공지를 조회한다 (번호가 없거나, 숫자가 아니거나, 없는 공지면 "존재하지 않는 공지입니다." → 공지 목록)
 */
public class NoticeDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		Integer no = InputCheck.toInt(request.getParameter("no"));

		NoticeService noticeService = new NoticeServiceImpl();
		NoticeVO notice = (no == null) ? null : noticeService.getNotice(no);
		if (notice == null) {
			return AccessUtil.alert(request, "존재하지 않는 공지입니다.", "/notice/list.do");
		}

		request.setAttribute("notice", notice);
		return "/notice/detail.jsp";
	}

}
