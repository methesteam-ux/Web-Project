package kr.ac.kopo.util;

import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

/**
 * 레시피 사진 저장·삭제 (File-003, Sec-007).
 *
 * - 사진은 배포된 웹 애플리케이션 안의 /upload/recipe/ 폴더에 둔다. 폴더가 없으면 만든다.
 * - 저장 이름은 서버가 새로 만든다 (UUID 32글자 + .jpg 또는 .png). 사용자가 보낸 파일 이름·경로는 쓰지 않는다.
 * - DB 에는 저장 이름만 넣는다.
 */
public class PhotoUtil {

	/** 사진 폴더 (웹 경로) */
	public static final String PHOTO_DIR = "/upload/recipe";

	/** 한 파일 최대 크기 5MB (서버 한도 10MB 는 DispatcherServlet 의 @MultipartConfig) */
	private static final long MAX_SIZE = 5 * 1024 * 1024;

	/**
	 * 폼의 사진 칸(name="photo")을 꺼낸다. multipart 요청이 아니면 null.
	 * 서버 한도(10MB)를 넘는 파일이면 여기서 예외가 나서 공통 오류 화면으로 간다 (Sec-007).
	 */
	public static Part getPart(HttpServletRequest request) throws IOException, ServletException {
		String contentType = request.getContentType();
		if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("multipart/")) {
			return null;
		}
		return request.getPart("photo");
	}

	/** 사진을 골랐는지 (파일 이름이 있으면 고른 것으로 본다) */
	public static boolean isSelected(Part photo) {
		return photo != null && photo.getSubmittedFileName() != null && !photo.getSubmittedFileName().isEmpty();
	}

	/**
	 * 사진 검사 (Sec-007). 오류 문구를 돌려주고, 문제가 없거나 사진을 고르지 않았으면 null.
	 * 확장자는 jpg, png 만 (대소문자 무관, jpeg 는 받지 않음), 크기는 5MB 까지.
	 */
	public static String check(Part photo) {
		if (!isSelected(photo)) {
			return null;
		}
		if (extension(photo) == null) {
			return "사진은 jpg, png 파일만 올릴 수 있습니다.";
		}
		if (photo.getSize() > MAX_SIZE) {
			return "사진은 5MB 이하만 올릴 수 있습니다.";
		}
		return null;
	}

	/**
	 * 사진을 새 이름으로 저장하고 저장 이름을 돌려준다. check() 를 통과한 사진만 넘긴다.
	 */
	public static String save(Part photo, ServletContext context) throws IOException {
		String savedName = UUID.randomUUID().toString().replace("-", "") + "." + extension(photo);
		photo.write(new File(photoFolder(context), savedName).getAbsolutePath());
		return savedName;
	}

	/**
	 * 사진 파일을 지운다. 저장 이름이 없으면 아무것도 하지 않는다.
	 * 지우지 못해도 오류를 내지 않는다 (DB 처리는 끝난 것으로 본다, File-003).
	 */
	public static void delete(String savedName, ServletContext context) {
		// DB 에서 읽은 이름이 저장 이름 규칙(영문 소문자·숫자·밑줄 + .jpg/.png)일 때만 지운다 (다른 폴더의 파일을 지우지 않도록)
		if (savedName == null || !savedName.matches("[a-z0-9_]+\\.(jpg|png)")) {
			return;
		}
		try {
			File file = new File(photoFolder(context), savedName);
			if (file.exists() && !file.delete()) {
				System.out.println("사진 파일을 지우지 못했습니다: " + file.getAbsolutePath());
			}
		} catch (IOException e) {
			System.out.println("사진 파일을 지우지 못했습니다: " + savedName + " (" + e.getMessage() + ")");
		}
	}

	/** 소문자 확장자(jpg 또는 png). 그 밖이면 null */
	private static String extension(Part photo) {
		String fileName = photo.getSubmittedFileName();
		int dot = fileName.lastIndexOf('.');
		if (dot < 0) {
			return null;
		}
		String ext = fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
		return ext.equals("jpg") || ext.equals("png") ? ext : null;
	}

	/** 사진 폴더의 실제 위치. 없으면 만든다 */
	private static File photoFolder(ServletContext context) throws IOException {
		String realPath = context.getRealPath(PHOTO_DIR);
		if (realPath == null) {
			throw new IOException("사진 폴더 위치를 알 수 없습니다: " + PHOTO_DIR);
		}
		File folder = new File(realPath);
		if (!folder.isDirectory() && !folder.mkdirs()) {
			throw new IOException("사진 폴더를 만들지 못했습니다: " + realPath);
		}
		return folder;
	}
}
