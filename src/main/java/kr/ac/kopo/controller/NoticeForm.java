package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.InputCheck;

/**
 * 공지 등록·수정 폼의 입력값 읽기와 검사 (Admin-002).
 * 등록(F-21)과 수정(F-22)이 같은 규칙을 쓰므로 한곳에 모았다. (컨트롤러가 아니라 도우미 클래스)
 */
public class NoticeForm {

	/** 폼 입력값을 NoticeVO 로 읽는다. 앞뒤 공백을 지우고 줄바꿈을 맞춘다 */
	public static NoticeVO read(HttpServletRequest request) {
		NoticeVO notice = new NoticeVO();
		notice.setTitle(InputCheck.text(request.getParameter("title")));
		notice.setContent(InputCheck.text(request.getParameter("content")));
		return notice;
	}

	/** Admin-002 표 순서대로 검사해서 첫 번째 오류 문구를 돌려준다. 오류가 없으면 null */
	public static String validate(NoticeVO notice) {
		if (notice.getTitle().isEmpty()) {
			return "제목을 입력하세요.";
		}
		if (InputCheck.length(notice.getTitle()) > 50) {
			return "제목은 50자 이하로 입력하세요.";
		}
		if (notice.getContent().isEmpty()) {
			return "내용을 입력하세요.";
		}
		if (InputCheck.length(notice.getContent()) > 1000) {
			return "내용은 1000자 이하로 입력하세요.";
		}
		return null;
	}
}
