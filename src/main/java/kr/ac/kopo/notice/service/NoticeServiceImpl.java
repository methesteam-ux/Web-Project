package kr.ac.kopo.notice.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.notice.dao.NoticeDAO;
import kr.ac.kopo.notice.dao.NoticeDAOImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

public class NoticeServiceImpl implements NoticeService {

	private NoticeDAO noticeDAO = new NoticeDAOImpl();

	@Override
	public List<NoticeVO> getNoticeList() throws SQLException {
		return noticeDAO.selectAll();
	}

	@Override
	public NoticeVO getNotice(int no) throws SQLException {
		return noticeDAO.selectByNo(no);
	}

	@Override
	public void write(NoticeVO notice) throws SQLException {
		noticeDAO.insert(notice);
	}

	@Override
	public void modify(NoticeVO notice) throws SQLException {
		noticeDAO.update(notice);
	}

	@Override
	public void remove(int no) throws SQLException {
		noticeDAO.delete(no);
	}
}
