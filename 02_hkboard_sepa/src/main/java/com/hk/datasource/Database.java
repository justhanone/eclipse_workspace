package com.hk.datasource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class Database {
	
	//1단계: 드라이버 로딩
	public Database() {
		try {
			Class.forName("org.mariadb.jdbc.Driver");
			System.out.println("1단계: 드라이버 로딩 성공");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("1단계: 드라이버 로딩 실패");
			e.printStackTrace();
		}	
	}
	
	//2단계 DB 연결
	public Connection getConnection() throws SQLException {
		Connection conn=null;
		
		DataSource ds=null;
		try {
			//JNDI 초기화 작업(이름과 객체로 맵핑 관리)
			Context initCtx=new InitialContext();
			//"java:comp/env"에 접근
			//->Context.xml에 등록한 Resource 태그가 "java:comp/env" 안에 등록
			Context envCtx=(Context)initCtx.lookup("java:comp/env");
			//"jdbc/hk"라는 이름의 DataSource를 가져옴
			ds=(DataSource)envCtx.lookup("jdbc/hk");
			//connection 객체 얻기
			conn=ds.getConnection();

			
			/* 위의 코드 쓰기 편하게(복붙) 정리
			 Context initCtx=new InitialContext();
			 Context envCtx=(Context)initCtx.lookup("java:comp/env");
			 ds=(DataSource)envCtx.lookup("jdbc/hk");
			 conn=ds.getConnection(); 
			 */
		} catch (NamingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return conn;
	}
	
	
	//6단계 DB 닫기. 메서드로 선언
	public void close(ResultSet rs, PreparedStatement psmt, Connection conn) {
		try {
			if(rs != null) {
				rs.close();
			}
			if(psmt != null) {
				psmt.close();
			}
			if(conn != null) {
				conn.close();
			}
			System.out.println("6단계: DB 닫기 성공");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("6단계: DB 닫기 실패");
			e.printStackTrace();
		}
	}
}
