package kr.ac.kopo.recipe.vo;

/**
 * 레시피 (t_recipe). 화면에 함께 보여 줄 카테고리 이름, 작성자 이름, 좋아요 수도 담는다.
 */
public class RecipeVO {

	private int no;
	private int categoryNo;
	private String categoryName;  // t_category.name
	private String writerId;
	private String writerName;    // t_member.name
	private String title;
	private String summary;
	private int cookTime;         // 분
	private String ingredients;
	private String steps;
	private String photo;         // 사진 저장 이름. 없으면 null
	private int viewCnt;
	private String regDate;       // yyyy-mm-dd
	private int likeCnt;          // t_like 에서 센 값

	public RecipeVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getCategoryNo() {
		return categoryNo;
	}

	public void setCategoryNo(int categoryNo) {
		this.categoryNo = categoryNo;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getWriterId() {
		return writerId;
	}

	public void setWriterId(String writerId) {
		this.writerId = writerId;
	}

	public String getWriterName() {
		return writerName;
	}

	public void setWriterName(String writerName) {
		this.writerName = writerName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public int getCookTime() {
		return cookTime;
	}

	public void setCookTime(int cookTime) {
		this.cookTime = cookTime;
	}

	public String getIngredients() {
		return ingredients;
	}

	public void setIngredients(String ingredients) {
		this.ingredients = ingredients;
	}

	public String getSteps() {
		return steps;
	}

	public void setSteps(String steps) {
		this.steps = steps;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public int getViewCnt() {
		return viewCnt;
	}

	public void setViewCnt(int viewCnt) {
		this.viewCnt = viewCnt;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public int getLikeCnt() {
		return likeCnt;
	}

	public void setLikeCnt(int likeCnt) {
		this.likeCnt = likeCnt;
	}

	@Override
	public String toString() {
		return "RecipeVO [no=" + no + ", categoryNo=" + categoryNo + ", categoryName=" + categoryName
				+ ", writerId=" + writerId + ", writerName=" + writerName + ", title=" + title
				+ ", summary=" + summary + ", cookTime=" + cookTime + ", photo=" + photo
				+ ", viewCnt=" + viewCnt + ", regDate=" + regDate + ", likeCnt=" + likeCnt + "]";
	}

}
