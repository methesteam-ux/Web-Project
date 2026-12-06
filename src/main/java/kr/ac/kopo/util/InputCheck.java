package kr.ac.kopo.util;

/**
 * 입력값 검사 도우미 (User-001, User-006)
 * 화면의 maxlength, required 는 보조일 뿐이고, 서버에서 이 메서드로 다시 검사한다.
 */
public class InputCheck {

	/** null 이면 "" (비밀번호처럼 공백을 지우면 안 되는 값에 쓴다) */
	public static String value(String s) {
		return s == null ? "" : s;
	}

	/** null 이면 "", 아니면 앞뒤 공백을 지운다 */
	public static String trim(String s) {
		return s == null ? "" : s.trim();
	}

	/**
	 * 여러 줄 글: 줄바꿈을 LF 하나로 맞추고 앞뒤 공백을 지운다.
	 * 브라우저는 줄바꿈을 CR+LF(두 글자)로 보내므로, 줄바꿈을 한 글자로 세려면 먼저 바꿔야 한다.
	 */
	public static String text(String s) {
		return value(s).replace("\r\n", "\n").replace('\r', '\n').trim();
	}

	/** 글자 수 (한글·영문·이모지 모두 한 글자로 센다) */
	public static int length(String s) {
		return s.codePointCount(0, s.length());
	}

	/** 숫자로 바꾼다. 비었거나 숫자가 아니면 null (주소의 번호 등) */
	public static Integer toInt(String s) {
		try {
			return Integer.valueOf(trim(s));
		} catch (NumberFormatException e) {
			return null;
		}
	}

	/** 아이디: 영문 소문자로 시작하는 영문 소문자·숫자 4~20자 */
	public static boolean isValidId(String id) {
		return id.matches("[a-z][a-z0-9]{3,19}");
	}

	/** 비밀번호: 8~20자, 영문과 숫자를 각각 1자 이상 포함 */
	public static boolean isValidPassword(String password) {
		return password.length() >= 8 && password.length() <= 20
				&& password.matches(".*[A-Za-z].*")
				&& password.matches(".*[0-9].*");
	}

	/** 이름: 한글·영문·숫자 2~10자 (가-힣 은 한글 '가'~'힣') */
	public static boolean isValidName(String name) {
		return name.matches("[\\uAC00-\\uD7A3A-Za-z0-9]{2,10}");
	}
}
