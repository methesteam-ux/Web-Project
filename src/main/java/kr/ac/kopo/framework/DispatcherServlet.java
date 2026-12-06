package kr.ac.kopo.framework;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * 모든 *.do 요청을 받아 HandlerMapping에서 컨트롤러를 찾아 실행한다. (수업 예제 구조)
 *
 * 예제와 다른 점
 * 1. @MultipartConfig : 레시피 사진 업로드를 받기 위해 (Sec-007). 파일 10MB, 요청 전체 20MB
 * 2. init() 에서 WEB-INF/db.properties 를 읽어 ConnectionFactory 에 넘긴다 (File-001)
 * 3. 처리 주소(이름Process.do)에 GET으로 오면 처리하지 않고 메인으로 보낸다 (Sec-005)
 * 4. 등록되지 않은 주소는 404 (web.xml 의 error-page 로 공통 오류 화면)
 */
@WebServlet("*.do")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024, maxRequestSize = 20 * 1024 * 1024)
public class DispatcherServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private HandlerMapping mappings;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		mappings = new HandlerMapping();

		// DB 접속 정보 읽기 (소스에 쓰지 않음)
		Properties dbInfo = new Properties();
		try (InputStream in = config.getServletContext().getResourceAsStream("/WEB-INF/db.properties")) {
			if (in == null) {
				System.out.println("WEB-INF/db.properties 파일이 없습니다. db.properties.example 을 복사해 만드세요.");
			} else {
				dbInfo.load(new InputStreamReader(in, StandardCharsets.UTF_8));
				ConnectionFactory.setDbInfo(dbInfo);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String context = request.getContextPath();

		String uri = request.getRequestURI();
		uri = uri.substring(context.length());

		System.out.println("요청 URI : " + uri);

		// 데이터를 바꾸는 처리 주소는 POST로만 받는다 (Sec-005)
		if (uri.endsWith("Process.do") && "GET".equals(request.getMethod())) {
			response.sendRedirect(context + "/recipe/list.do");
			return;
		}

		Controller control = mappings.getController(uri);
		if (control == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		try {

			String callPage = control.handleRequest(request, response);

			if (callPage.startsWith("redirect:")) {
				// "redirect:/login.do" -> "/login.do"
				callPage = callPage.substring("redirect:".length());
				response.sendRedirect(context + callPage);
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(callPage);
				dispatcher.forward(request, response);
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}

	}

}
