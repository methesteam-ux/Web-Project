package kr.ac.kopo.recipe.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * t_recipe 테이블 처리.
 * 목록·상세는 카테고리 이름, 작성자 이름, 좋아요 수(t_like 에서 COUNT)를 함께 읽는다.
 */
public class RecipeDAOImpl implements RecipeDAO {

	/** 목록·상세 공통 SELECT (조건과 정렬은 뒤에 붙인다) */
	private static final String SELECT_RECIPE =
			  "select r.no, r.category_no, c.name as category_name, r.writer_id, m.name as writer_name, "
			+ "       r.title, r.summary, r.cook_time, r.ingredients, r.steps, r.photo, r.view_cnt, "
			+ "       to_char(r.reg_date, 'yyyy-mm-dd') as reg_date, "
			+ "       (select count(*) from t_like l where l.recipe_no = r.no) as like_cnt "
			+ "  from t_recipe r "
			+ "  join t_category c on c.category_no = r.category_no "
			+ "  join t_member m on m.id = r.writer_id ";

	@Override
	public List<RecipeVO> selectList(String keyword, int categoryNo) throws SQLException {

		boolean byKeyword  = !keyword.isEmpty();
		boolean byCategory = categoryNo != 0;

		// 조건 4가지(없음 / 검색어만 / 카테고리만 / 둘 다)를 고정된 문자열로 고른다. 값은 모두 ? 로 넣는다 (Sec-001)
		String where;
		if (byKeyword && byCategory) {
			where = " where upper(r.title) like upper(?) escape '\\' and r.category_no = ? ";
		} else if (byKeyword) {
			where = " where upper(r.title) like upper(?) escape '\\' ";
		} else if (byCategory) {
			where = " where r.category_no = ? ";
		} else {
			where = "";
		}
		String sql = SELECT_RECIPE + where + " order by r.no desc ";

		List<RecipeVO> list = new ArrayList<RecipeVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			int i = 1;
			if (byKeyword) {
				// 검색어 안의 % _ 는 글자 그대로 찾도록 \ 를 붙이고, 앞뒤 % 는 자바에서 붙인다
				String escaped = keyword.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
				pstmt.setString(i++, "%" + escaped + "%");
			}
			if (byCategory) {
				pstmt.setInt(i++, categoryNo);
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					list.add(toRecipe(rs));
				}
			}
		}
		return list;
	}

	@Override
	public List<RecipeVO> selectByWriter(String writerId) throws SQLException {

		String sql = SELECT_RECIPE + " where r.writer_id = ? order by r.no desc ";

		List<RecipeVO> list = new ArrayList<RecipeVO>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, writerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					list.add(toRecipe(rs));
				}
			}
		}
		return list;
	}

	@Override
	public List<String> selectPhotosByWriter(String writerId) throws SQLException {

		String sql = "select photo from t_recipe where writer_id = ? and photo is not null ";

		List<String> list = new ArrayList<String>();

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, writerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					list.add(rs.getString("photo"));
				}
			}
		}
		return list;
	}

	@Override
	public RecipeVO selectByNo(int no) throws SQLException {

		String sql = SELECT_RECIPE + " where r.no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return toRecipe(rs);
				}
			}
		}
		return null;
	}

	@Override
	public int increaseViewCnt(int no) throws SQLException {

		String sql = "update t_recipe set view_cnt = view_cnt + 1 where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			return pstmt.executeUpdate();
		}
	}

	@Override
	public void insert(RecipeVO recipe) throws SQLException {

		String sql  = "insert into t_recipe (no, category_no, writer_id, title, summary, cook_time, ";
			   sql += "                      ingredients, steps, photo, view_cnt, reg_date) ";
			   sql += "values (seq_t_recipe_no.nextval, ?, ?, ?, ?, ?, ?, ?, ?, 0, sysdate) ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, recipe.getCategoryNo());
			pstmt.setString(2, recipe.getWriterId());
			pstmt.setString(3, recipe.getTitle());
			pstmt.setString(4, recipe.getSummary());   // 비었으면 null
			pstmt.setInt(5, recipe.getCookTime());
			pstmt.setString(6, recipe.getIngredients());
			pstmt.setString(7, recipe.getSteps());
			pstmt.setString(8, recipe.getPhoto());     // 사진이 없으면 null

			pstmt.executeUpdate();
		}
	}

	@Override
	public void update(RecipeVO recipe) throws SQLException {

		// 사진은 새 사진이 있을 때만 바꾼다: ? 가 null 이면 nvl 이 지금 값(photo)을 그대로 쓴다
		String sql  = "update t_recipe ";
			   sql += "   set category_no = ?, title = ?, summary = ?, cook_time = ?, ingredients = ?, steps = ?, ";
			   sql += "       photo = nvl(?, photo) ";
			   sql += " where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, recipe.getCategoryNo());
			pstmt.setString(2, recipe.getTitle());
			pstmt.setString(3, recipe.getSummary());
			pstmt.setInt(4, recipe.getCookTime());
			pstmt.setString(5, recipe.getIngredients());
			pstmt.setString(6, recipe.getSteps());
			pstmt.setString(7, recipe.getPhoto());     // 새 사진 저장 이름 또는 null
			pstmt.setInt(8, recipe.getNo());

			pstmt.executeUpdate();
		}
	}

	@Override
	public void delete(int no) throws SQLException {

		String sql = "delete from t_recipe where no = ? ";

		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, no);
			pstmt.executeUpdate();
		}
	}

	/** 조회 결과 한 줄을 RecipeVO 로 */
	private RecipeVO toRecipe(ResultSet rs) throws SQLException {
		RecipeVO recipe = new RecipeVO();
		recipe.setNo(rs.getInt("no"));
		recipe.setCategoryNo(rs.getInt("category_no"));
		recipe.setCategoryName(rs.getString("category_name"));
		recipe.setWriterId(rs.getString("writer_id"));
		recipe.setWriterName(rs.getString("writer_name"));
		recipe.setTitle(rs.getString("title"));
		recipe.setSummary(rs.getString("summary"));
		recipe.setCookTime(rs.getInt("cook_time"));
		recipe.setIngredients(rs.getString("ingredients"));
		recipe.setSteps(rs.getString("steps"));
		recipe.setPhoto(rs.getString("photo"));
		recipe.setViewCnt(rs.getInt("view_cnt"));
		recipe.setRegDate(rs.getString("reg_date"));
		recipe.setLikeCnt(rs.getInt("like_cnt"));
		return recipe;
	}
}
