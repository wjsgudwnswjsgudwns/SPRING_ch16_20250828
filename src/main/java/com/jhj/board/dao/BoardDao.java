package com.jhj.board.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.jhj.board.dto.BoardDto;

public class BoardDao {

	private String driverName = "com.mysql.jdbc.Driver";
	private String url = "jdbc:mysql://localhost:3306/springdb?serverTimezone=Asia/Seoul";
	private String username= "root";
	private String password = "12345";
	
	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	
	public void write(String bname,String btitle,String bcontent) {
		String sql = "INSERT INTO boardtbl(bname,btitle,bcontent,bhit) "
				+ "VALUES (?,?,?,0)";
		
		try {
			Class.forName(driverName);
			conn = DriverManager.getConnection(url, username, password);
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, bname);
			pstmt.setString(2, btitle);
			pstmt.setString(3, bcontent);
			
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} try {
			if(pstmt != null) {
				pstmt.close();
			}
			if(conn != null) {
				conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public List<BoardDto> boardlist() { // 게시판 모든글 가져오기
		String sql = "SELECT * FROM boardtbl ORDER BY bnum DESC";
		List<BoardDto> boardDtos = new ArrayList<BoardDto>();
		try {
			Class.forName(driverName);
			conn = DriverManager.getConnection(url, username, password);
			pstmt = conn.prepareStatement(sql);
			
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				int bnum = rs.getInt("bnum");
				String btitle = rs.getString("btitle");
				String bcontent = rs.getString("bcontent");
				String bname = rs.getString("bname");
				int bhit = rs.getInt("bhit");
				String bdate = rs.getString("bdate");
				
				BoardDto boardDto = new BoardDto(bnum, btitle, bcontent, bname, bhit, bdate);
				boardDtos.add(boardDto);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} try {
			if(rs != null) {
				rs.close();
			}
			if(pstmt != null) {
				pstmt.close();
			}
			if(conn != null) {
				conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return boardDtos;
	}
	
	public BoardDto contentView(String bnum) {
		bhitUpdate(bnum);
		
		String sql = "SELECT * FROM boardtbl WHERE bnum=?";
		BoardDto boardDto = new BoardDto();
		try {
			Class.forName(driverName);
			conn = DriverManager.getConnection(url, username, password);
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, bnum);
			
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				int bnum1 = rs.getInt("bnum");
				String btitle = rs.getString("btitle");
				String bcontent = rs.getString("bcontent");
				String bname = rs.getString("bname");
				int bhit = rs.getInt("bhit");
				String bdate = rs.getString("bdate");
				
				boardDto = new BoardDto(bnum1, btitle, bcontent, bname, bhit, bdate);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} try {
			if(rs != null) {
				rs.close();
			}
			if(pstmt != null) {
				pstmt.close();
			}
			if(conn != null) {
				conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return boardDto;
	}
	
	public void bhitUpdate (String bnum) {
		String sql = "UPDATE boardtbl SET bhit=bhit+1 WHERE bnum=?";

		try {
			Class.forName(driverName);
			conn = DriverManager.getConnection(url, username, password);
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, bnum);
			
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} try {
			if(pstmt != null) {
				pstmt.close();
			}
			if(conn != null) {
				conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
}
