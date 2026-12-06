package kr.ac.kopo.member.service;

import java.sql.SQLException;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberService {

	/** 이미 가입된 아이디인지 */
	boolean isIdUsed(String id) throws SQLException;

	/**
	 * 회원가입. member 의 password 는 평문으로 받아 해시해서 저장한다.
	 * 같은 아이디로 동시에 가입해 저장에 실패하면 false
	 */
	boolean join(MemberVO member) throws SQLException;
}
