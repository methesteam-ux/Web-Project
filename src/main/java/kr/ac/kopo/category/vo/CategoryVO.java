package kr.ac.kopo.category.vo;

/**
 * 카테고리 (t_category). 1 한식 ~ 7 기타 고정 (Data-004)
 */
public class CategoryVO {

	private int categoryNo;
	private String name;

	public CategoryVO() {
	}

	public CategoryVO(int categoryNo, String name) {
		this.categoryNo = categoryNo;
		this.name = name;
	}

	public int getCategoryNo() {
		return categoryNo;
	}

	public void setCategoryNo(int categoryNo) {
		this.categoryNo = categoryNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "CategoryVO [categoryNo=" + categoryNo + ", name=" + name + "]";
	}

}
