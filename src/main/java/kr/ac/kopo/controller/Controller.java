package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 모든 컨트롤러가 구현하는 인터페이스. (수업 예제 구조)
 * 반환값이 JSP 경로면 forward, "redirect:/주소.do" 면 redirect 한다.
 */
public interface Controller {

	String handleRequest(HttpServletRequest request, HttpServletResponse response)
				throws Exception;
}
