package kr.ac.kopo.comment.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.comment.dao.CommentDAO;
import kr.ac.kopo.comment.dao.CommentDAOImpl;
import kr.ac.kopo.comment.vo.CommentVO;

public class CommentServiceImpl implements CommentService {

	private CommentDAO commentDAO = new CommentDAOImpl();

	@Override
	public List<CommentVO> getCommentList(int recipeNo) throws SQLException {
		return commentDAO.selectByRecipe(recipeNo);
	}

	@Override
	public void write(CommentVO comment) throws SQLException {
		commentDAO.insert(comment);
	}

	@Override
	public CommentVO getComment(int no) throws SQLException {
		return commentDAO.selectByNo(no);
	}

	@Override
	public void remove(int no) throws SQLException {
		commentDAO.delete(no);
	}
}
