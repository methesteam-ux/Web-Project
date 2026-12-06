package kr.ac.kopo.comment.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;

public interface CommentService {

	/** 레시피 상세 아래 댓글 목록 (먼저 쓴 순서) */
	List<CommentVO> getCommentList(int recipeNo) throws SQLException;

	/** 댓글 등록. 로그인·레시피 확인·입력 검사는 컨트롤러가 먼저 한다 */
	void write(CommentVO comment) throws SQLException;
}
