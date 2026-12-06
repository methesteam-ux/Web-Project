package kr.ac.kopo.member.service;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import kr.ac.kopo.member.dao.MemberDAO;
import kr.ac.kopo.member.dao.MemberDAOImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.PasswordUtil;

public class MemberServiceImpl implements MemberService {

	private MemberDAO memberDAO = new MemberDAOImpl();

	@Override
	public boolean isIdUsed(String id) throws SQLException {
		return memberDAO.selectById(id) != null;
	}

	@Override
	public boolean join(MemberVO member) throws SQLException {

		MemberVO newMember = new MemberVO();
		newMember.setId(member.getId());
		newMember.setPassword(PasswordUtil.hash(member.getPassword()));
		newMember.setName(member.getName());

		try {
			memberDAO.insert(newMember);
			return true;
		} catch (SQLIntegrityConstraintViolationException e) {
			// 중복 검사와 저장 사이에 누가 같은 아이디로 먼저 가입한 경우 (기본키 중복)
			return false;
		}
	}

	@Override
	public MemberVO login(String id, String password) throws SQLException {
		return memberDAO.selectByIdAndPassword(id, PasswordUtil.hash(password));
	}

	@Override
	public MemberVO getMember(String id) throws SQLException {
		return memberDAO.selectById(id);
	}

	@Override
	public boolean checkPassword(String id, String password) throws SQLException {
		return memberDAO.selectByIdAndPassword(id, PasswordUtil.hash(password)) != null;
	}

	@Override
	public void updateMyInfo(String id, String name, String newPassword) throws SQLException {
		MemberVO member = new MemberVO();
		member.setId(id);
		member.setName(name);
		if (newPassword != null) {
			member.setPassword(PasswordUtil.hash(newPassword));
		}
		memberDAO.update(member);
	}

	@Override
	public List<MemberVO> getMemberList() throws SQLException {
		return memberDAO.selectAll();
	}

	@Override
	public void removeMember(String id) throws SQLException {
		memberDAO.delete(id);
	}
}
