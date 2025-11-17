package com.hk.board.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.hk.board.dtos.HkDto;
import com.hk.datasource.Database;

public class HkDao extends Database{
	
	public HkDao() {
		super(); //얘가 생략되어서 나타남. 그냥 이렇게 쓸 수도 있음.
		//이거 하자마자 extends Database 덕분에 부모 클래스인 Database의 생성자=드라이버 로딩이 실행된다.
		//Database() 라는 생성자가 바로 실행돼서 암것도 안써도 됨
	}
	
	//글 목록 조회 기능: 여러개의 행이 반환-->반환 타입? List여야함
	public List<HkDto> getAllList() {
		List<HkDto> list=new ArrayList<>();
		
		Connection conn=null;
		PreparedStatement psmt=null;
		ResultSet rs=null;
		
		String sql="SELECT SEQ, ID, TITLE, CONTENT, REGDATE "
					+ " FROM HKBOARD ORDER BY REGDATE DESC"; //각 문장이 만나는 시작과 끝은 공백이 한 칸씩 있어야 함
		try {
			conn=getConnection();
			psmt=conn.prepareStatement(sql);
			rs=psmt.executeQuery();
			
			while(rs.next()) {
				//java에서 사용할 수 있게 DB의 쿼리를 맵핑해서 가져온다.
				//--> rs.getString=String sql의 query를 executeQuery해서 가져온거니까 그걸 가져와서 넣는 과정
				
				HkDto dto=new HkDto();
				dto.setSeq(rs.getInt(1));
				dto.setId(rs.getString(2));
				dto.setTitle(rs.getString(3));
				dto.setContent(rs.getString(4));
				dto.setRegDate(rs.getDate(5)); 
				list.add(dto);
				System.out.println(dto);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(rs, psmt, conn);
		}
		return list;
	}
	
	
	//새로운 글 등록 기능:insert문 실행, 반환 값은 inset된 행의 개수=int형을 통한 boolean
	public boolean insertBoard(HkDto dto) {
		int count=0;
		
		Connection conn=null;
		PreparedStatement psmt=null;
		
		String sql="INSERT INTO HKBOARD "
				+ " VALUES(NULL,?,?,?,SYSDATE()) "; //각 문장이 만나는 시작과 끝은 공백이 한 칸씩 있어야 함
		//1단계는 맨 위의 생성자에서 한 driver 로딩
		try {
			conn=getConnection(); //2단계
			
			psmt=conn.prepareStatement(sql); //3단계
			//0은 seq=NULL
			psmt.setString(1, dto.getId());
			psmt.setString(2, dto.getTitle());
			psmt.setString(3, dto.getContent());
			
			count=psmt.executeUpdate(); //4단계
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(null, psmt, conn); //rs !=null일때 실행하는거니까 rs=null 넣음으로서 실행 안하기.
		}
		
		
		return count>0?true:false;
	}
	
	
	//글 상세보기: select where절, 반환값은 HkDto
	public HkDto getBoard(int seq) {
		
		HkDto dto=new HkDto();
		
		Connection conn=null;
		PreparedStatement psmt=null;
		ResultSet rs=null;
		
		String sql="SELECT SEQ, ID, TITLE, CONTENT, REGDATE "
					+ " FROM HKBOARD WHERE SEQ=?";
		
		try {
			conn=getConnection();
			psmt=conn.prepareStatement(sql);
			psmt.setInt(1, seq); //seq의 타입이 int니까 setInt
			rs=psmt.executeQuery(); //select는 executeQuery(), insert/delete/update=executeUpdate()
			
			while(rs.next()) {
				//java에서 사용할 수 있게 DB의 쿼리를 맵핑해서 가져온다.
				//--> rs.getString=String sql의 query를 executeQuery해서 가져온거니까 그걸 가져와서 넣는 과정
				
				dto.setSeq(rs.getInt(1));
				dto.setId(rs.getString(2));
				dto.setTitle(rs.getString(3));
				dto.setContent(rs.getString(4));
				dto.setRegDate(rs.getDate(5)); 
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(rs, psmt, conn);
		}
		return dto;	
	}
	
	//update문
	public boolean updateBoard(HkDto dto) {
		int count=0;
		Connection conn=null;
		PreparedStatement psmt=null;
		
		String sql="UPDATE HKBOARD SET CONTENT=? WHERE SEQ=?"; //각 문장이 만나는 시작과 끝은 공백이 한 칸씩 있어야 함
		//1단계는 맨 위의 생성자에서 한 driver 로딩
		try {
			conn=getConnection(); //2단계
			
			psmt=conn.prepareStatement(sql); //3단계
			//0은 seq=NULL
			psmt.setString(1, dto.getContent());
			psmt.setInt(2, dto.getSeq());
			
			count=psmt.executeUpdate(); //4단계
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(null, psmt, conn); //rs !=null일때 실행하는거니까 rs=null 넣음으로서 실행 안하기.
		}
		return count>0?true:false;
	}
	
	//delete문
	public boolean deleteBoard(int seq) {
		int count=0;
		Connection conn=null;
		PreparedStatement psmt=null;
		
		String sql="DELETE FROM HKBOARD WHERE SEQ=?"; //각 문장이 만나는 시작과 끝은 공백이 한 칸씩 있어야 함
		//1단계는 맨 위의 생성자에서 한 driver 로딩
		try {
			conn=getConnection(); //2단계
			
			psmt=conn.prepareStatement(sql); //3단계
			//0은 seq=NULL
			psmt.setInt(1, seq);
			
			count=psmt.executeUpdate(); //4단계
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			close(null, psmt, conn); //rs !=null일때 실행하는거니까 rs=null 넣음으로서 실행 안하기.
		}
		
		
		return count>0?true:false;
	}
}
