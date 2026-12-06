package kr.ac.kopo.comment.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * t_comment 테이블 처리. 목록은 작성자 이름을 함께 읽는다.
 */
public class CommentDAOImpl implements CommentDAO {

	/** 공통 SELECT (조건과 정렬은 뒤에 붙인다). 작성 일시는 yyyy-mm-dd hh24:mi (UI-003) */
	private static final String SELECT_COMMENT =
			  "select c.no, c.recipe_no, c.writer_id, m.name as writer_name, c.content, "
			+ "       to_char(c.reg_date, 'yyyy-mm-dd hh24:mi') as reg_date "
			+ "  from t_comment c "
			+ "  join t_member m on m.id = c.writer_id ";

	@Override
	public List<CommentVO> selectByRecipe(int recipeNo) throws SQLException {

		String sql = SELECT_COMMENT + " where c.recipe_no = ? order by c.no ";

		List<CommentVO> list = new ArrayList<CommentVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, recipeNo);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					list.add(toComment(rs));
				}
			}
		}
		return list;
	}

	@Override
	public void insert(CommentVO comment) throws SQLException {

		String sql  = "insert into t_comment (no, recipe_no, writer_id, content, reg_date) ";
			   sql += "values (seq_t_comment_no.nextval, ?, ?, ?, sysdate) ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, comment.getRecipeNo());
			pstmt.setString(2, comment.getWriterId());
			pstmt.setString(3, comment.getContent());

			pstmt.executeUpdate();
		}
	}

	@Override
	public CommentVO selectByNo(int no) throws SQLException {

		String sql = SELECT_COMMENT + " where c.no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return toComment(rs);
				}
			}
		}
		return null;
	}

	@Override
	public void delete(int no) throws SQLException {

		String sql = "delete from t_comment where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.executeUpdate();
		}
	}

	/** 조회 결과 한 줄을 CommentVO 로 */
	private CommentVO toComment(ResultSet rs) throws SQLException {
		CommentVO comment = new CommentVO();
		comment.setNo(rs.getInt("no"));
		comment.setRecipeNo(rs.getInt("recipe_no"));
		comment.setWriterId(rs.getString("writer_id"));
		comment.setWriterName(rs.getString("writer_name"));
		comment.setContent(rs.getString("content"));
		comment.setRegDate(rs.getString("reg_date"));
		return comment;
	}
}
