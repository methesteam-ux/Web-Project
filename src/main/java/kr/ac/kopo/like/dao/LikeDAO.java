package kr.ac.kopo.like.dao;

import java.sql.SQLException;

import kr.ac.kopo.like.vo.LikeVO;

public interface LikeDAO {

	/** 이 회원이 이 레시피에 좋아요를 했는지 */
	boolean exists(LikeVO like) throws SQLException;

	/** 좋아요 저장. 이미 있으면(기본키 중복) 아무것도 하지 않는다 (Data-003) */
	void insert(LikeVO like) throws SQLException;

	/** 좋아요 취소 */
	void delete(LikeVO like) throws SQLException;
}
