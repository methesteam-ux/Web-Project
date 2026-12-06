package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;

/**
 * 회원가입 처리 (F-01, User-001, Sec-006). POST /joinProcess.do
 *
 * 작업순서
 * 1. 로그인 상태면 메인으로
 * 2. 입력값 추출 (아이디·이름은 앞뒤 공백 제거, 비밀번호는 그대로)
 * 3. 아이디 형식 → 아이디 중복 → 비밀번호 형식 → 비밀번호 확인 → 이름 순서로 검사, 첫 번째 오류 하나만 보여 준다
 * 4. 저장 (비밀번호는 해시, 회원 구분 U)
 * 5-1. 오류가 있으면 가입 폼에 다시 표시 (아이디·이름 유지, 비밀번호 비움)
 * 5-2. 성공하면 알림 후 로그인 화면
 */
public class JoinProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		if (AccessUtil.getUser(request) != null) {
			return "redirect:" + AccessUtil.MAIN_URL;
		}

		String id            = InputCheck.trim(request.getParameter("id"));
		String password      = InputCheck.value(request.getParameter("password"));
		String passwordCheck = InputCheck.value(request.getParameter("passwordCheck"));
		String name          = InputCheck.trim(request.getParameter("name"));

		MemberService memberService = new MemberServiceImpl();

		String errorMsg = null;
		if (id.isEmpty()) {
			errorMsg = "아이디를 입력하세요.";
		} else if (!InputCheck.isValidId(id)) {
			errorMsg = "아이디는 영문 소문자로 시작하는 4~20자의 영문 소문자·숫자로 입력하세요.";
		} else if (memberService.isIdUsed(id)) {
			errorMsg = "이미 사용 중인 아이디입니다.";
		} else if (!InputCheck.isValidPassword(password)) {
			errorMsg = "비밀번호는 영문과 숫자를 섞어 8~20자로 입력하세요.";
		} else if (!password.equals(passwordCheck)) {
			errorMsg = "비밀번호 확인이 일치하지 않습니다.";
		} else if (!InputCheck.isValidName(name)) {
			errorMsg = "이름은 2~10자로 입력하세요.";
		}

		MemberVO member = new MemberVO(id, password);
		member.setName(name);

		if (errorMsg == null && !memberService.join(member)) {
			errorMsg = "이미 사용 중인 아이디입니다.";
		}

		if (errorMsg != null) {
			// 폼에 다시 표시할 값 (비밀번호는 넘기지 않는다)
			MemberVO input = new MemberVO();
			input.setId(id);
			input.setName(name);

			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("member", input);
			return "/member/joinForm.jsp";
		}

		return AccessUtil.alert(request, "회원가입이 완료되었습니다. 로그인해 주세요.", "/login.do");
	}

}
