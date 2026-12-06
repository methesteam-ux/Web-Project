package kr.ac.kopo.notice.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;

public interface NoticeDAO {

	/** 공지 목록 (최근 공지가 위, 내용은 읽지 않음) */
	List<NoticeVO> selectAll() throws SQLException;

	/** 공지 하나 (없으면 null) */
	NoticeVO selectByNo(int no) throws SQLException;

	/** 공지 등록 (번호는 시퀀스, 등록일은 sysdate) */
	void insert(NoticeVO notice) throws SQLException;

	/** 공지 수정 (제목, 내용. 작성자·등록일은 그대로) */
	void update(NoticeVO notice) throws SQLException;

	/** 공지 삭제 */
	void delete(int no) throws SQLException;
}
