package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.util.AccessUtil;

/**
 * 레시피 등록 화면 (F-11, S-03). GET /recipe/write.do
 */
public class RecipeWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		CategoryService categoryService = new CategoryServiceImpl();
		request.setAttribute("categoryList", categoryService.getCategoryList());

		return "/recipe/writeForm.jsp";
	}

}
