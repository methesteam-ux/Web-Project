package kr.ac.kopo.notice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * t_notice 테이블 처리. 작성자 이름을 함께 읽는다.
 */
public class NoticeDAOImpl implements NoticeDAO {

	@Override
	public List<NoticeVO> selectAll() throws SQLException {

		String sql  = "select n.no, n.writer_id, m.name as writer_name, n.title, ";
			   sql += "       to_char(n.reg_date, 'yyyy-mm-dd') as reg_date ";
			   sql += "  from t_notice n ";
			   sql += "  join t_member m on m.id = n.writer_id ";
			   sql += " order by n.no desc ";

		List<NoticeVO> list = new ArrayList<NoticeVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
		) {
			while (rs.next()) {
				NoticeVO notice = new NoticeVO();
				notice.setNo(rs.getInt("no"));
				notice.setWriterId(rs.getString("writer_id"));
				notice.setWriterName(rs.getString("writer_name"));
				notice.setTitle(rs.getString("title"));
				notice.setRegDate(rs.getString("reg_date"));
				list.add(notice);
			}
		}
		return list;
	}

	@Override
	public NoticeVO selectByNo(int no) throws SQLException {

		String sql  = "select n.no, n.writer_id, m.name as writer_name, n.title, n.content, ";
			   sql += "       to_char(n.reg_date, 'yyyy-mm-dd') as reg_date ";
			   sql += "  from t_notice n ";
			   sql += "  join t_member m on m.id = n.writer_id ";
			   sql += " where n.no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					NoticeVO notice = new NoticeVO();
					notice.setNo(rs.getInt("no"));
					notice.setWriterId(rs.getString("writer_id"));
					notice.setWriterName(rs.getString("writer_name"));
					notice.setTitle(rs.getString("title"));
					notice.setContent(rs.getString("content"));
					notice.setRegDate(rs.getString("reg_date"));
					return notice;
				}
			}
		}
		return null;
	}

	@Override
	public void insert(NoticeVO notice) throws SQLException {

		String sql  = "insert into t_notice (no, writer_id, title, content, reg_date) ";
			   sql += "values (seq_t_notice_no.nextval, ?, ?, ?, sysdate) ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, notice.getWriterId());
			pstmt.setString(2, notice.getTitle());
			pstmt.setString(3, notice.getContent());
			pstmt.executeUpdate();
		}
	}

	@Override
	public void update(NoticeVO notice) throws SQLException {

		String sql = "update t_notice set title = ?, content = ? where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, notice.getTitle());
			pstmt.setString(2, notice.getContent());
			pstmt.setInt(3, notice.getNo());
			pstmt.executeUpdate();
		}
	}

	@Override
	public void delete(int no) throws SQLException {

		String sql = "delete from t_notice where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.executeUpdate();
		}
	}
}
