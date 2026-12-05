package com.example;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 서블릿 + JDBC + Oracle 연결을 한 번에 확인하는 테스트용 서블릿.
 * 브라우저에서 http://localhost:8080/myproject/dbtest 로 접속합니다.
 *
 * 접속 정보는 WEB-INF/db.properties 에서 읽습니다. (Git에 올라가지 않는 파일)
 * 처음에는 WEB-INF/db.properties.example 을 복사해 db.properties 로 만들고 값을 채우세요.
 */
@WebServlet("/dbtest")
public class DbTestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();

        Properties db = new Properties();
        try (InputStream in = getServletContext().getResourceAsStream("/WEB-INF/db.properties")) {
            if (in == null) {
                out.println("WEB-INF/db.properties 파일이 없습니다. db.properties.example 을 복사해 만드세요.");
                return;
            }
            db.load(new InputStreamReader(in, StandardCharsets.UTF_8));
        }

        try {
            // WEB-INF/lib 의 드라이버는 Tomcat에서 자동 등록되지 않을 수 있어 직접 불러옵니다.
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            out.println("ojdbc11.jar 를 찾을 수 없습니다. WEB-INF/lib 에 넣었는지 확인하세요.");
            return;
        }

        String sql = "SELECT USER, SYS_CONTEXT('USERENV', 'CON_NAME') FROM dual";
        try (Connection conn = DriverManager.getConnection(
                     db.getProperty("db.url"), db.getProperty("db.user"), db.getProperty("db.password"));
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            rs.next();
            out.println("DB 연결 성공: " + rs.getString(1) + " @ " + rs.getString(2));
        } catch (Exception e) {
            out.println("DB 연결 실패: " + e.getMessage());
        }
    }
}
