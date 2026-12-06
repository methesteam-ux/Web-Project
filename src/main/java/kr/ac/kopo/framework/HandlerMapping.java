package kr.ac.kopo.framework;

import java.util.HashMap;
import java.util.Map;

import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.controller.DbTestController;
import kr.ac.kopo.controller.JoinController;
import kr.ac.kopo.controller.JoinProcessController;
import kr.ac.kopo.controller.LoginController;
import kr.ac.kopo.controller.LoginProcessController;
import kr.ac.kopo.controller.RecipeListController;

/**
 * 요청 주소와 컨트롤러를 짝지어 둔다. (수업 예제 구조)
 * 주소 목록은 프로젝트URI정보.txt 와 같게 유지한다.
 */
public class HandlerMapping {

	private Map<String, Controller> mappings;

	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();

		// 회원
		mappings.put("/join.do", new JoinController());
		mappings.put("/joinProcess.do", new JoinProcessController());
		mappings.put("/login.do", new LoginController());
		mappings.put("/loginProcess.do", new LoginProcessController());

		// 레시피
		mappings.put("/recipe/list.do", new RecipeListController());

		// 임시: DB 연결 확인 (F-02 로그인이 끝나면 지운다)
		mappings.put("/dbtest.do", new DbTestController());
	}

	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
