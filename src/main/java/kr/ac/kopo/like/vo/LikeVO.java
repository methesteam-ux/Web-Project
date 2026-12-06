package kr.ac.kopo.like.vo;

/**
 * 좋아요 (t_like). Like-001, Data-003
 * (레시피 번호, 회원 아이디)가 함께 기본키라서 한 사람은 한 레시피에 한 번만 좋아요를 한다.
 */
public class LikeVO {

	private int recipeNo;
	private String memberId;
	private String regDate;

	public LikeVO() {
	}

	public LikeVO(int recipeNo, String memberId) {
		this.recipeNo = recipeNo;
		this.memberId = memberId;
	}

	public int getRecipeNo() {
		return recipeNo;
	}

	public void setRecipeNo(int recipeNo) {
		this.recipeNo = recipeNo;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	@Override
	public String toString() {
		return "LikeVO [recipeNo=" + recipeNo + ", memberId=" + memberId + ", regDate=" + regDate + "]";
	}

}
