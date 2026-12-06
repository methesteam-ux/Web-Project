package kr.ac.kopo.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import kr.ac.kopo.category.service.CategoryService;
import kr.ac.kopo.category.service.CategoryServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recipe.service.RecipeService;
import kr.ac.kopo.recipe.service.RecipeServiceImpl;
import kr.ac.kopo.recipe.vo.RecipeVO;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.InputCheck;
import kr.ac.kopo.util.PhotoUtil;

/**
 * 레시피 수정 처리 (F-12, Recipe-005, File-003, Sec-007). POST /recipe/updateProcess.do (multipart)
 *
 * 작업순서
 * 1. 로그인 검사 → 번호 확인 → 레시피가 있는지 → 작성자인지
 *    (화면에서 버튼을 숨겨도, 번호를 바꿔 보낼 수 있으므로 여기서 DB 의 작성자로 다시 확인한다)
 * 2. 입력값 검사 (등록과 같은 규칙, RecipeForm. 사진은 맨 끝)
 * 3-1. 오류가 있으면 수정 폼에 다시 표시 (입력한 값은 모두 남기고, 지금 사진을 다시 보여 준다)
 * 3-2. 새 사진을 골랐으면 저장하고 UPDATE (고르지 않았으면 사진은 그대로)
 *      UPDATE 가 실패하면 새 사진 파일을 지우고, 성공하면 예전 사진 파일을 지운다
 * 4. 알림 후 그 레시피 상세로
 */
public class RecipeUpdateProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String denied = AccessUtil.needLogin(request);
		if (denied != null) {
			return denied;
		}

		// 사진 칸을 먼저 꺼낸다. 서버 한도(10MB)를 넘는 파일이면 여기서 예외 → 공통 오류 화면 (Sec-007)
		Part photo = PhotoUtil.getPart(request);

		Integer no = InputCheck.toInt(request.getParameter("no"));
		if (no == null) {
			return AccessUtil.alert(request, "잘못된 요청입니다.", AccessUtil.MAIN_URL);
		}

		RecipeService recipeService = new RecipeServiceImpl();
		RecipeVO saved = recipeService.getRecipe(no);
		if (saved == null) {
			return AccessUtil.alert(request, "존재하지 않는 레시피입니다.", AccessUtil.MAIN_URL);
		}

		MemberVO userVO = AccessUtil.getUser(request);
		if (!saved.getWriterId().equals(userVO.getId())) {
			return AccessUtil.noPermission(request);
		}

		RecipeVO recipe = RecipeForm.read(request);
		recipe.setNo(no);
		recipe.setPhoto(saved.getPhoto());   // 수정 폼에 지금 사진을 다시 보여 줄 때 씀

		String errorMsg = RecipeForm.validate(recipe, photo, request);
		if (errorMsg != null) {
			CategoryService categoryService = new CategoryServiceImpl();
			request.setAttribute("categoryList", categoryService.getCategoryList());
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("recipe", recipe);
			return "/recipe/updateForm.jsp";
		}

		// 새 사진이 있으면 저장 이름을, 없으면 null 을 넘긴다 (null 이면 DAO 가 사진 열을 그대로 둔다)
		ServletContext context = request.getServletContext();
		String newPhoto = PhotoUtil.isSelected(photo) ? PhotoUtil.save(photo, context) : null;
		recipe.setPhoto(newPhoto);

		try {
			recipeService.modify(recipe);
		} catch (Exception e) {
			PhotoUtil.delete(newPhoto, context);   // DB 를 못 바꿨으면 새 사진을 지운다
			throw e;
		}

		if (newPhoto != null) {
			PhotoUtil.delete(saved.getPhoto(), context);   // 새 사진으로 바꿨으면 예전 사진을 지운다
		}

		return AccessUtil.alert(request, "레시피가 수정되었습니다.", "/recipe/detail.do?no=" + no);
	}

}
