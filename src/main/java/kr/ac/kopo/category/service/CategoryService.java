package kr.ac.kopo.category.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.category.vo.CategoryVO;

public interface CategoryService {

	/** 카테고리 전체 (검색 상자, 등록·수정 폼의 선택 상자용) */
	List<CategoryVO> getCategoryList() throws SQLException;

	/** DB 에 있는 카테고리 번호인지 */
	boolean exists(int categoryNo) throws SQLException;
}
