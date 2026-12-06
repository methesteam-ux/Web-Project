package kr.ac.kopo.notice.vo;

/**
 * 공지 (t_notice). Notice-001, Admin-002
 * writerName 은 t_member 와 조인해서 읽는 값, regDate 는 'yyyy-mm-dd' 글자. 공지에는 조회수가 없다.
 */
public class NoticeVO {

	private int no;
	private String writerId;
	private String writerName;
	private String title;
	private String content;
	private String regDate;

	public NoticeVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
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
		return "NoticeVO [no=" + no + ", writerId=" + writerId + ", writerName=" + writerName + ", title=" + title
				+ ", content=" + content + ", regDate=" + regDate + "]";
	}

}
