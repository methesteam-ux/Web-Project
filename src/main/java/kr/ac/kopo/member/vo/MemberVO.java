package kr.ac.kopo.member.vo;

/**
 * 회원 (t_member). 로그인하면 세션 속성 userVO 로 저장한다.
 * 세션에 넣을 때는 password 를 비워 둔다 (F-02).
 */
public class MemberVO {

	private String id;
	private String password;
	private String name;
	private String type;     // S 관리자, U 일반 회원
	private String regDate;  // 가입일 yyyy-mm-dd (SQL 의 TO_CHAR 로 만든다)

	public MemberVO() {
	}

	public MemberVO(String id, String password) {
		this.id = id;
		this.password = password;
	}

	public MemberVO(String id, String password, String name, String type) {
		this.id = id;
		this.password = password;
		this.name = name;
		this.type = type;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	// 비밀번호는 로그에 남지 않도록 넣지 않는다
	@Override
	public String toString() {
		return "MemberVO [id=" + id + ", name=" + name + ", type=" + type + ", regDate=" + regDate + "]";
	}

}
