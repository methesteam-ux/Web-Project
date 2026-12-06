package kr.ac.kopo.notice.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;

public interface NoticeService {

	/** 공지 목록 (최근 공지가 위) */
	List<NoticeVO> getNoticeList() throws SQLException;

	/** 공지 하나 (없으면 null) */
	NoticeVO getNotice(int no) throws SQLException;
}
