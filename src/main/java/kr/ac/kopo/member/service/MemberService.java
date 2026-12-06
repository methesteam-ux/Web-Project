package kr.ac.kopo.member.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberService {

	/** 이미 가입된 아이디인지 */
	boolean isIdUsed(String id) throws SQLException;

	/**
	 * 회원가입. member 의 password 는 평문으로 받아 해시해서 저장한다.
	 * 같은 아이디로 동시에 가입해 저장에 실패하면 false
	 */
	boolean join(MemberVO member) throws SQLException;

	/**
	 * 로그인. 비밀번호는 평문으로 받아 해시한 값으로 조회한다.
	 * 맞는 회원이 없으면 null. 돌려주는 VO 에는 비밀번호가 없다
	 */
	MemberVO login(String id, String password) throws SQLException;

	/** 회원 정보 (비밀번호 없음). 없으면 null */
	MemberVO getMember(String id) throws SQLException;

	/** 비밀번호(평문)가 맞는지 */
	boolean checkPassword(String id, String password) throws SQLException;

	/** 내 정보 수정. newPassword(평문)가 null 이면 비밀번호는 그대로 둔다 */
	void updateMyInfo(String id, String name, String newPassword) throws SQLException;

	/** 전체 회원 목록 (최근 가입한 회원이 위). 관리자 확인은 컨트롤러가 먼저 한다 */
	List<MemberVO> getMemberList() throws SQLException;

	/** 회원 강제 탈퇴. 관리자 확인·대상 확인(관리자 계정은 막음)은 컨트롤러가 먼저 한다 */
	void removeMember(String id) throws SQLException;
}
