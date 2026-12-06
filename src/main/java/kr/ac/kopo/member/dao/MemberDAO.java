package kr.ac.kopo.member.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberDAO {

	/** 아이디로 회원 조회 (비밀번호는 읽지 않음). 없으면 null */
	MemberVO selectById(String id) throws SQLException;

	/** 아이디와 비밀번호(해시값)가 맞는 회원 조회 (비밀번호는 읽지 않음). 없으면 null */
	MemberVO selectByIdAndPassword(String id, String passwordHash) throws SQLException;

	/** 회원 저장 (password 는 해시값). 같은 아이디가 있으면 SQLIntegrityConstraintViolationException */
	void insert(MemberVO member) throws SQLException;

	/** 이름 수정. member 의 password(해시값)가 null 이 아니면 비밀번호도 바꾼다 */
	void update(MemberVO member) throws SQLException;

	/** 전체 회원 목록 (최근 가입한 회원이 위, 비밀번호는 읽지 않음). 관리자 회원 관리 */
	List<MemberVO> selectAll() throws SQLException;

	/** 회원 삭제. 그 회원의 레시피·댓글·좋아요는 DB 의 ON DELETE CASCADE 로 함께 지워진다 (Data-002) */
	void delete(String id) throws SQLException;
}
