package kr.ac.kopo.comment.vo;

/**
 * 댓글 (t_comment). Cmt-001, Cmt-002
 * writerName 은 t_member 와 조인해서 읽는 값, regDate 는 'yyyy-mm-dd hh24:mi' 글자 (UI-003)
 */
public class CommentVO {

	private int no;
	private int recipeNo;
	private String writerId;
	private String writerName;
	private String content;
	private String regDate;

	public CommentVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getRecipeNo() {
		return recipeNo;
	}

	public void setRecipeNo(int recipeNo) {
		this.recipeNo = recipeNo;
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

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	@Override
	public String toString() {
		return "CommentVO [no=" + no + ", recipeNo=" + recipeNo + ", writerId=" + writerId + ", writerName=" + writerName
				+ ", content=" + content + ", regDate=" + regDate + "]";
	}

}
