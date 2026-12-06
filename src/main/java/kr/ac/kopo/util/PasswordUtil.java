package kr.ac.kopo.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 비밀번호 해시 (Sec-006)
 * 비밀번호를 그대로 저장하지 않고 SHA-256 해시값(16진수 소문자 64자)으로 바꾼다.
 * 회원가입, 로그인, 내 정보 수정 세 곳이 모두 이 메서드를 쓴다.
 * 한계: 솔트(salt)를 쓰지 않아 같은 비밀번호는 같은 해시값이 된다.
 */
public class PasswordUtil {

	public static String hash(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));

			StringBuilder sb = new StringBuilder();
			for (byte b : digest) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();

		} catch (NoSuchAlgorithmException e) {
			// SHA-256 은 자바에 기본으로 들어 있어서 여기로 올 일은 없다
			throw new IllegalStateException(e);
		}
	}
}
