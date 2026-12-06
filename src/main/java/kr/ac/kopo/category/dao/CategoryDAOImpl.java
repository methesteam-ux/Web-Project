package kr.ac.kopo.category.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.category.vo.CategoryVO;
import kr.ac.kopo.util.ConnectionFactory;

public class CategoryDAOImpl implements CategoryDAO {

	@Override
	public List<CategoryVO> selectAll() throws SQLException {

		String sql  = "select category_no, name ";
			   sql += "  from t_category ";
			   sql += " order by category_no ";

		List<CategoryVO> list = new ArrayList<CategoryVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
		) {
			while (rs.next()) {
				list.add(new CategoryVO(rs.getInt("category_no"), rs.getString("name")));
			}
		}
		return list;
	}
}
