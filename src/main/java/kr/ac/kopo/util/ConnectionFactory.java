package kr.ac.kopo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DB 연결을 만든다. (수업 예제 구조: new ConnectionFactory().getConnection())
 *
 * 예제와 다른 점
 * 1. 접속 정보(url, user, password)를 소스에 쓰지 않는다. DispatcherServlet 이 시작할 때
 *    WEB-INF/db.properties 를 읽어 setDbInfo() 로 넘겨 준다 (File-001)
 * 2. 연결에 실패하면 null 을 돌려주지 않고 SQLException 을 던진다.
 *    그래야 DAO 에서 NullPointerException 대신 공통 오류 화면으로 간다 (UI-002)
 */
public class ConnectionFactory {

	private static Properties dbInfo;

	public static void setDbInfo(Properties info) {
		dbInfo = info;
	}

	public Connection getConnection() throws SQLException {

		if (dbInfo == null) {
			throw new SQLException("DB 접속 정보가 없습니다. WEB-INF/db.properties 를 확인하세요.");
		}

		try {
			// 1단계 : 드라이버 로딩
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			throw new SQLException("ojdbc11.jar 를 찾을 수 없습니다. WEB-INF/lib 를 확인하세요.", e);
		}

		// 2단계 : DB 접속 후 Connection 객체 얻기
		String url      = dbInfo.getProperty("db.url");
		String user     = dbInfo.getProperty("db.user");
		String password = dbInfo.getProperty("db.password");

		return DriverManager.getConnection(url, user, password);
	}

}
