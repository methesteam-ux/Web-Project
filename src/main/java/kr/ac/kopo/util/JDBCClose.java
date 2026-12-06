package kr.ac.kopo.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * DB 자원을 닫는다. (수업 예제 구조)
 * try-with-resources 를 쓰지 않을 때 finally 에서 부른다.
 */
public class JDBCClose {

	public static void close(Connection conn, Statement stmt) {
		// 5단계 : DB 연결 종료
		if (stmt != null) {
			try {
				stmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if (conn != null) {
			try {
				conn.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public static void close(Connection conn, Statement stmt, ResultSet rs) {
		if (rs != null) {
			try {
				rs.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		close(conn, stmt);
	}
}
