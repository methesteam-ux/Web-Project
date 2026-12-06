package kr.ac.kopo.member.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * t_member 테이블 처리.
 * 수업 예제와 달리 예외를 여기서 삼키지 않고 위로 던진다. (DB 오류는 공통 오류 화면으로, UI-002)
 */
public class MemberDAOImpl implements MemberDAO {

	@Override
	public MemberVO selectById(String id) throws SQLException {

		String sql  = "select id, name, type, to_char(reg_date, 'yyyy-mm-dd') as reg_date ";
			   sql += "  from t_member ";
			   sql += " where id = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return toMember(rs);
				}
			}
		}
		return null;
	}

	@Override
	public MemberVO selectByIdAndPassword(String id, String passwordHash) throws SQLException {

		String sql  = "select id, name, type, to_char(reg_date, 'yyyy-mm-dd') as reg_date ";
			   sql += "  from t_member ";
			   sql += " where id = ? and password = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			pstmt.setString(2, passwordHash);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return toMember(rs);
				}
			}
		}
		return null;
	}

	@Override
	public void insert(MemberVO member) throws SQLException {

		String sql  = "insert into t_member (id, password, name, type, reg_date) ";
			   sql += "values (?, ?, ?, 'U', sysdate) ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());

			pstmt.executeUpdate();
		}
	}

	@Override
	public void update(MemberVO member) throws SQLException {

		// 새 비밀번호가 있을 때와 없을 때 SQL 을 고른다 (값은 모두 ? 로 넣는다)
		boolean withPassword = member.getPassword() != null;

		String sql;
		if (withPassword) {
			sql  = "update t_member set name = ?, password = ? ";
			sql += " where id = ? ";
		} else {
			sql  = "update t_member set name = ? ";
			sql += " where id = ? ";
		}

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			int i = 1;
			pstmt.setString(i++, member.getName());
			if (withPassword) {
				pstmt.setString(i++, member.getPassword());
			}
			pstmt.setString(i++, member.getId());

			pstmt.executeUpdate();
		}
	}

	@Override
	public List<MemberVO> selectAll() throws SQLException {

		// 정렬은 날짜 글자(별칭 reg_date)가 아니라 실제 가입 시각(m.reg_date)으로 한다. 시각이 같으면 아이디 순
		String sql  = "select m.id, m.name, m.type, to_char(m.reg_date, 'yyyy-mm-dd') as reg_date ";
			   sql += "  from t_member m ";
			   sql += " order by m.reg_date desc, m.id ";

		List<MemberVO> list = new ArrayList<MemberVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
		) {
			while (rs.next()) {
				list.add(toMember(rs));
			}
		}
		return list;
	}

	@Override
	public void delete(String id) throws SQLException {

		String sql = "delete from t_member where id = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			pstmt.executeUpdate();
		}
	}

	/** 조회 결과 한 줄을 MemberVO 로 (비밀번호는 넣지 않는다) */
	private MemberVO toMember(ResultSet rs) throws SQLException {
		MemberVO member = new MemberVO();
		member.setId(rs.getString("id"));
		member.setName(rs.getString("name"));
		member.setType(rs.getString("type"));
		member.setRegDate(rs.getString("reg_date"));
		return member;
	}
}
