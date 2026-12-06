package kr.ac.kopo.like.service;

import java.sql.SQLException;

import kr.ac.kopo.like.dao.LikeDAO;
import kr.ac.kopo.like.dao.LikeDAOImpl;
import kr.ac.kopo.like.vo.LikeVO;

public class LikeServiceImpl implements LikeService {

	private LikeDAO likeDAO = new LikeDAOImpl();

	@Override
	public boolean isLiked(int recipeNo, String memberId) throws SQLException {
		return likeDAO.exists(new LikeVO(recipeNo, memberId));
	}

	@Override
	public void toggle(int recipeNo, String memberId) throws SQLException {
		LikeVO like = new LikeVO(recipeNo, memberId);
		if (likeDAO.exists(like)) {
			likeDAO.delete(like);   // 이미 눌렀으면 취소
		} else {
			likeDAO.insert(like);   // 아직이면 좋아요
		}
	}
}
