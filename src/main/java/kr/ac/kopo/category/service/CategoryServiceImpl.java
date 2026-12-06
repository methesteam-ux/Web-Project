package kr.ac.kopo.category.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.category.dao.CategoryDAO;
import kr.ac.kopo.category.dao.CategoryDAOImpl;
import kr.ac.kopo.category.vo.CategoryVO;

public class CategoryServiceImpl implements CategoryService {

	private CategoryDAO categoryDAO = new CategoryDAOImpl();

	@Override
	public List<CategoryVO> getCategoryList() throws SQLException {
		return categoryDAO.selectAll();
	}

	@Override
	public boolean exists(int categoryNo) throws SQLException {
		for (CategoryVO category : categoryDAO.selectAll()) {
			if (category.getCategoryNo() == categoryNo) {
				return true;
			}
		}
		return false;
	}
}
