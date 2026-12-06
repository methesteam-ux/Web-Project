package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 레시피 목록 (메인 화면). F-08, F-09
 * 지금은 화면 틀만 보여 준다. 목록 조회와 검색은 F-08, F-09 에서 채운다.
 */
public class RecipeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		return "/recipe/list.jsp";
	}

}
