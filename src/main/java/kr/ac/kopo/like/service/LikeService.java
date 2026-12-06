package kr.ac.kopo.like.service;

import java.sql.SQLException;

public interface LikeService {

	/** 이 회원이 이 레시피에 좋아요를 했는지 (상세 화면의 버튼 글자) */
	boolean isLiked(int recipeNo, String memberId) throws SQLException;

	/** 좋아요가 없으면 저장, 있으면 취소한다 (Like-001) */
	void toggle(int recipeNo, String memberId) throws SQLException;
}
