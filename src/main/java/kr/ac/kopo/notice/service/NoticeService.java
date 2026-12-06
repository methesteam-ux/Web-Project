package kr.ac.kopo.notice.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;

public interface NoticeService {

	/** 공지 목록 (최근 공지가 위) */
	List<NoticeVO> getNoticeList() throws SQLException;

	/** 공지 하나 (없으면 null) */
	NoticeVO getNotice(int no) throws SQLException;

	/** 공지 등록. 관리자 확인·입력 검사는 컨트롤러가 먼저 한다 */
	void write(NoticeVO notice) throws SQLException;

	/** 공지 수정. 관리자 확인·입력 검사는 컨트롤러가 먼저 한다 */
	void modify(NoticeVO notice) throws SQLException;

	/** 공지 삭제. 관리자 확인은 컨트롤러가 먼저 한다 */
	void remove(int no) throws SQLException;
}
