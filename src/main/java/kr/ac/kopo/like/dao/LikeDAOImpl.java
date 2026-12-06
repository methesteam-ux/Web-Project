package kr.ac.kopo.like.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import kr.ac.kopo.like.vo.LikeVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * t_like 테이블 처리.
 */
public class LikeDAOImpl implements LikeDAO {

	/** Oracle 기본키(유일) 중복 오류 번호 ORA-00001 */
	private static final int DUPLICATE_KEY = 1;

	@Override
	public boolean exists(LikeVO like) throws SQLException {

		String sql = "select count(*) from t_like where recipe_no = ? and member_id = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, like.getRecipeNo());
			pstmt.setString(2, like.getMemberId());

			try (ResultSet rs = pstmt.executeQuery()) {
				rs.next();
				return rs.getInt(1) > 0;
			}
		}
	}

	@Override
	public void insert(LikeVO like) throws SQLException {

		String sql = "insert into t_like (recipe_no, member_id, reg_date) values (?, ?, sysdate) ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, like.getRecipeNo());
			pstmt.setString(2, like.getMemberId());
			pstmt.executeUpdate();

		} catch (SQLIntegrityConstraintViolationException e) {
			// 버튼을 빠르게 두 번 누르는 등으로 이미 저장된 경우: 기본키가 막아 주므로 그냥 넘어간다 (Data-003)
			// 그 밖의 제약 오류(없는 레시피·회원 등)는 그대로 던진다
			if (e.getErrorCode() != DUPLICATE_KEY) {
				throw e;
			}
		}
	}

	@Override
	public void delete(LikeVO like) throws SQLException {

		String sql = "delete from t_like where recipe_no = ? and member_id = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, like.getRecipeNo());
			pstmt.setString(2, like.getMemberId());
			pstmt.executeUpdate();
		}
	}
}
