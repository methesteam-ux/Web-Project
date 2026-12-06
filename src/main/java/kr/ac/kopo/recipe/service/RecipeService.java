package kr.ac.kopo.recipe.service;

import java.sql.SQLException;
import java.util.List;

import kr.ac.kopo.recipe.vo.RecipeVO;

public interface RecipeService {

	/** 레시피 목록 (최신순). keyword "" 이면 검색어 없음, categoryNo 0 이면 전체 */
	List<RecipeVO> getRecipeList(String keyword, int categoryNo) throws SQLException;

	/** 내가 쓴 레시피 목록 (최신순, F-06) */
	List<RecipeVO> getMyRecipeList(String writerId) throws SQLException;

	/** 한 회원이 쓴 레시피들의 사진 저장 이름 (F-20 회원 강제 탈퇴) */
	List<String> getPhotoListByWriter(String writerId) throws SQLException;

	/** 상세 보기: 조회수를 1 올리고 레시피를 돌려준다. 없으면 null */
	RecipeVO viewRecipe(int no) throws SQLException;

	/** 레시피 한 개 (조회수는 그대로). 없으면 null. 수정·삭제의 작성자 확인용 */
	RecipeVO getRecipe(int no) throws SQLException;

	/** 레시피 등록. 작성자(writerId)는 컨트롤러가 세션 아이디로 넣는다 */
	void write(RecipeVO recipe) throws SQLException;

	/** 레시피 수정. 작성자 확인은 컨트롤러가 먼저 한다 */
	void modify(RecipeVO recipe) throws SQLException;

	/** 레시피 삭제. 작성자·관리자 확인은 컨트롤러가 먼저 한다 */
	void remove(int no) throws SQLException;
}
