package kr.ac.kopo.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 접근 권한 검사 도우미 (F-05, User-004, Sec-003)
 *
 * Filter 를 쓰지 않고 컨트롤러 맨 앞에서 부른다.
 * need... 메서드는 통과하면 null, 막으면 알림 화면 경로를 돌려준다.
 *
 *   String denied = AccessUtil.needLogin(request);
 *   if (denied != null) return denied;
 *
 * 작성자 검사는 컨트롤러가 DB에서 읽은 작성자 아이디와 getUser(request).getId() 를 비교하고,
 * 다르면 return AccessUtil.noPermission(request); 로 막는다.
 */
public class AccessUtil {

	/** 알림 화면 (S-14) */
	public static final String ALERT_PAGE = "/common/alert.jsp";

	/** 메인 화면 주소 */
	public static final String MAIN_URL = "/recipe/list.do";

	/** 세션의 로그인 정보. 로그인하지 않았으면 null (세션을 새로 만들지 않는다) */
	public static MemberVO getUser(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			return null;
		}
		return (MemberVO) session.getAttribute("userVO");
	}

	/** 관리자(회원 구분 S)인지 */
	public static boolean isAdmin(MemberVO user) {
		return user != null && "S".equals(user.getType());
	}

	/** 알림 후 이동. msg 는 서버가 정한 문장만 넣는다 (Sec-002). url 은 컨텍스트 경로 뒤 부분 */
	public static String alert(HttpServletRequest request, String msg, String url) {
		request.setAttribute("msg", msg);
		request.setAttribute("url", url);
		return ALERT_PAGE;
	}

	/** 로그인 필요 기능. 비로그인이면 ① 로그인 화면으로 */
	public static String needLogin(HttpServletRequest request) {
		if (getUser(request) != null) {
			return null;
		}
		return alert(request, "로그인이 필요한 기능입니다.", "/login.do");
	}

	/** 관리자 전용 기능. 비로그인이면 ①, 일반 회원이면 ③ 메인으로 */
	public static String needAdmin(HttpServletRequest request) {
		MemberVO user = getUser(request);
		if (user == null) {
			return alert(request, "로그인이 필요한 기능입니다.", "/login.do");
		}
		if (!isAdmin(user)) {
			return alert(request, "관리자만 사용할 수 있습니다.", MAIN_URL);
		}
		return null;
	}

	/** 작성자가 아닐 때 ② 메인으로 */
	public static String noPermission(HttpServletRequest request) {
		return alert(request, "권한이 없습니다.", MAIN_URL);
	}
}
