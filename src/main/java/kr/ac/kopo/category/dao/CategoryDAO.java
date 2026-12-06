package kr.ac.kopo.category.dao;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.category.vo.CategoryVO;

public interface CategoryDAO {

	/** 카테고리 전체 (번호 순) */
	List<CategoryVO> selectAll() throws SQLException;
}
