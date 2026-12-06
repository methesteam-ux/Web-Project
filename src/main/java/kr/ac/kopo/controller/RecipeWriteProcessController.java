package kr.ac.kopo.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.PhotoUtil;

/**
 * 레시피 등록 처리 (F-11, Recipe-004, File-003, Sec-007). POST /recipe/writeProcess.do (multipart)
 *
 * 작업순서
 * 1. 로그인 검사 (F-05)
 * 2. 입력값을 읽어 Recipe-004 표 순서대로 검사 (카테고리는 DB 에 있는 번호인지 확인, 사진은 맨 끝)
 * 3-1. 오류가 있으면 등록 폼에 다시 표시 (입력한 값은 모두 남긴다. 사진은 다시 골라야 한다)
 * 3-2. 사진을 골랐으면 새 이름으로 저장하고, 작성자는 세션 아이디로 정해 INSERT
 *      INSERT 가 실패하면 방금 저장한 사진 파일을 지운다
 * 4. 알림 후 레시피 목록
 */
public class RecipeWriteProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		// 사진 칸을 먼저 꺼낸다. 서버 한도(10MB)를 넘는 파일이면 여기서 예외 → 공통 오류 화면 (Sec-007)
		Part photo = PhotoUtil.getPart(request);

		RecipeVO recipe = RecipeForm.read(request);
		String errorMsg = RecipeForm.validate(recipe, photo, request);

		if (errorMsg != null) {
			CategoryService categoryService = new CategoryServiceImpl();
			request.setAttribute("categoryList", categoryService.getCategoryList());
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("recipe", recipe);
			return "/recipe/writeForm.jsp";
		}

		// 작성자는 화면에서 받지 않고 세션 아이디로 정한다
		recipe.setWriterId(AccessUtil.getUser(request).getId());

		ServletContext context = request.getServletContext();
		if (PhotoUtil.isSelected(photo)) {
			recipe.setPhoto(PhotoUtil.save(photo, context));
		}

		RecipeService recipeService = new RecipeServiceImpl();
		try {
			recipeService.write(recipe);
		} catch (Exception e) {
			PhotoUtil.delete(recipe.getPhoto(), context);   // DB 에 못 넣었으면 저장한 사진도 지운다
			throw e;
		}

		return AccessUtil.alert(request, "레시피가 등록되었습니다.", AccessUtil.MAIN_URL);
	}

}
