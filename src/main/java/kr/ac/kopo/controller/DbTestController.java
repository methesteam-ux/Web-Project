package kr.ac.kopo.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.util.AccessUtil;
import kr.ac.kopo.util.ConnectionFactory;

/**
 * 임시: DB 연결 확인용. /dbtest.do
 * ConnectionFactory 가 db.properties 를 읽어 접속하는지 확인한다.
 * 실패하면 예외가 나서 공통 오류 화면으로 가고, 원인은 Tomcat 로그에 남는다.
 * F-02 로그인이 끝나면 HandlerMapping 의 등록과 함께 지운다.
 */
public class DbTestController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		String sql = "select user, sys_context('USERENV', 'CON_NAME') from dual";

		String msg;
		try (
				Connection conn = new ConnectionFactory().getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
		) {
			rs.next();
			msg = "DB 연결 성공: " + rs.getString(1) + " @ " + rs.getString(2);
		}

		return AccessUtil.alert(request, msg, "/recipe/list.do");
	}

}
