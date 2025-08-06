package project.com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import project.com.dto.ProjectProductDto;
import project.com.dto.ProjectUserDto;

public class ProjectUserDao {
	
	private Connection getConnection() throws Exception {
		String driverName="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://10.32.11.226/project";
		String username="summer";
		String pw="1234";		
		Class.forName(driverName);
		Connection conn=DriverManager.getConnection(url,username,pw);			
		return conn;
	}
	//id 중복 체크
	public int idck(String user_id) {
		int idcnt=0;
		try {
			Connection conn=getConnection();
			String sql="select count(*) idcnt from user where user_id=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, user_id);
			
			ResultSet rs=pstmt.executeQuery();
			rs.next();
			idcnt=rs.getInt("idcnt");
			rs.close();
			pstmt.close();
			conn.close();	
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return idcnt;
	}
	//닉네임 중복 체크
	public int nicknameck(String user_name2) {
		int cnt=0;
		try {
			Connection conn=getConnection();
			String sql="select count(*) cnt from user where user_name2=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, user_name2);
			ResultSet rs=pstmt.executeQuery();
			rs.next();
			cnt=rs.getInt("cnt");
			rs.close();
			pstmt.close();
			conn.close();		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return cnt;
	}

	//랜덤 숫자
	private String randomNumber(int length) {
	    StringBuilder sb = new StringBuilder();
	    for (int i = 0; i < length; i++) {
	        int digit = (int)(Math.random() * 10);  // 0~9
	        sb.append(digit);
	    }
	    return sb.toString();
	}
	//탈퇴 시 update
	   public void deleteUpdate(int user_code) {
	       try {
	           Connection conn = getConnection();

	           // 1. user_name 변경
	           String randomPassword = randomNumber(20);
	           String newName = "(알수없음)";
	           String sql = "UPDATE user SET user_name = ?, user_pw = ? WHERE user_code = ?";
	           PreparedStatement pstmt = conn.prepareStatement(sql);
	           pstmt.setString(1, newName);
	           pstmt.setString(2, "del" + randomPassword);
	           pstmt.setInt(3, user_code);
	           pstmt.executeUpdate();
	           pstmt.close();

	           
	           String checkSql = "SELECT user_name FROM user WHERE user_code = ?";
	           PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
	           checkPstmt.setInt(1, user_code);
	           ResultSet rs = checkPstmt.executeQuery();

	           if (rs.next()) {
	               String currentName = rs.getString("user_name");
	               if ("(알수없음)".equals(currentName)) {
	                   String updateProductStatus = "UPDATE product SET status = '판매완료' WHERE seller_code = ?";
	                   PreparedStatement pstmt2 = conn.prepareStatement(updateProductStatus);
	                   pstmt2.setInt(1, user_code);
	                   pstmt2.executeUpdate();
	                   pstmt2.close();
	               }
	           }

	           rs.close();
	           checkPstmt.close();
	           conn.close();
	       } catch (Exception e) {
	           e.printStackTrace();
	       }
	   }
	
	// 판매상품조회
	public List<ProjectProductDto> getSellingProductsByUser(int user_code) {
	       List<ProjectProductDto> list = new ArrayList<>();
	       String sql = "SELECT * FROM product WHERE seller_code = ?";

	       try (Connection conn = getConnection();
	            PreparedStatement pstmt = conn.prepareStatement(sql)) {
	           pstmt.setInt(1, user_code);
	           ResultSet rs = pstmt.executeQuery();

	           while (rs.next()) {
	               ProjectProductDto dto = new ProjectProductDto();
	               dto.setProduct_code(rs.getInt("product_code"));
	               dto.setProduct_name(rs.getString("product_name"));
	               dto.setPrice(rs.getString("price"));
	               dto.setLikes(rs.getInt("likes"));
	               dto.setPreg_date(rs.getDate("preg_date"));
	               // 필요에 따라 필드 추가
	               list.add(dto);
	           }
	           rs.close();
	       } catch (Exception e) {
	           e.printStackTrace();
	       }
	       return list;
	   }
	public void nicknameCk() {
		
	
	}
	public List<ProjectProductDto> getWishedProductsByUser(int user_code) {
	    List<ProjectProductDto> list = new ArrayList<>();
	    String sql = "SELECT * FROM wishlist w JOIN product p ON w.product_code = p.product_code WHERE w.user_code = ?";
	    
	    try (Connection conn = getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, user_code);
	        ResultSet rs = pstmt.executeQuery();
	        
	        while (rs.next()) {
	            ProjectProductDto dto = new ProjectProductDto();
	            dto.setProduct_code(rs.getInt("product_code"));
	            dto.setProduct_name(rs.getString("product_name"));
	            dto.setPrice(rs.getString("price"));
	            dto.setLikes(rs.getInt("likes"));
	            dto.setPreg_date(rs.getDate("preg_date"));
	            // 필요한 필드 추가
	            list.add(dto);
	        }
	        rs.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
	
	public int insert(ProjectUserDto dto) {
		int result=0;
		try {
			Connection conn=getConnection();
			String sql="insert into user (user_name2,user_name,user_id,user_pw,phone,email,region) VALUES (?,?,?,?,?,?,?)";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1,dto.getUser_name2());
			pstmt.setString(2,dto.getUser_name());
			pstmt.setString(3,dto.getUser_id());
			pstmt.setString(4,dto.getUser_pw());
			pstmt.setString(5,dto.getPhone());			
			pstmt.setString(6,dto.getEmail());			
			pstmt.setString(7,dto.getRegion());			
			result=pstmt.executeUpdate();
			pstmt.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	public void delete(int user_code) {
		try {
			Connection conn=getConnection();
			String sql="delete from user where user_code=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setInt(1, user_code);
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public ProjectUserDto select(String user_id) {
		ProjectUserDto dto=new ProjectUserDto();
		try {
			Connection conn=getConnection();
			String sql="select * from user where user_id=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, user_id);
			ResultSet rs=pstmt.executeQuery();
			if (rs.next()) {
				dto.setUser_code(rs.getInt("user_code"));
				dto.setUser_name2(rs.getString("user_name2"));
				dto.setUser_name(rs.getString("user_name"));
				dto.setUser_id(rs.getString("user_id"));
				dto.setUser_pw(rs.getString("user_pw"));
				dto.setPhone(rs.getString("phone"));
				dto.setEmail(rs.getString("email"));
				dto.setRegion(rs.getString("region"));	
				dto.setReg_date(rs.getDate("reg_date"));
			}
			rs.close();
			pstmt.close();
			conn.close();		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return dto;
		
	}
	
	public void update(ProjectUserDto dto) {
		try {
			Connection conn=getConnection();
			String sql="update user set user_name2=?,user_name=?,user_id=?,user_pw =?,phone =?,email =?,region =? where user_code=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, dto.getUser_name2());
			pstmt.setString(2, dto.getUser_name());			
			pstmt.setString(3, dto.getUser_id());			
			pstmt.setString(4, dto.getUser_pw());
			pstmt.setString(5, dto.getPhone());
			pstmt.setString(6, dto.getEmail());
			pstmt.setString(7, dto.getRegion());
			pstmt.setInt(8, dto.getUser_code());
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}			
	}
}
