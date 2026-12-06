package kr.ac.kopo.comment.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;

public interface CommentDAO {

	/** 한 레시피의 댓글 목록 (먼저 쓴 댓글이 위) */
	List<CommentVO> selectByRecipe(int recipeNo) throws SQLException;

	/** 댓글 등록 (번호는 시퀀스, 작성일은 sysdate) */
	void insert(CommentVO comment) throws SQLException;

	/** 댓글 하나 (없으면 null). 삭제 권한 확인과 돌아갈 레시피 번호에 쓴다 */
	CommentVO selectByNo(int no) throws SQLException;

	/** 댓글 삭제 */
	void delete(int no) throws SQLException;
}
