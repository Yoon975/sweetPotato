package project.com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import project.com.dto.ProjectDealDto;
import project.com.dto.ProjectProductDto;

public class DealDao {
    private Connection getConnection() throws Exception {
        String driverName="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://10.32.11.226/project";
        String username="summer";
        String pw="1234";
        Class.forName(driverName);
        return DriverManager.getConnection(url, username, pw);
    }
    
     public void insertDeal(ProjectDealDto dto) {
    	 try {
    		 Connection conn = getConnection();
    		 String sql="INSERT INTO deal (buyer_code, buyer_name2, product_code, method, seller_code, seller_name2) VALUES (?, ?, ?, ?, ?, ?)";
    		 PreparedStatement pstmt = conn.prepareStatement(sql);
    		 pstmt.setInt(1, dto.getBuyer_code());
    		 pstmt.setString(2, dto.getBuyer_name2());
    		 pstmt.setInt(3, dto.getProduct_code());
    		 pstmt.setString(4, dto.getMethod());
    		 pstmt.setInt(5, dto.getSeller_code());
    		 pstmt.setString(6, dto.getSeller_name2());
    		 pstmt.executeUpdate();
    		 pstmt.close();
    		 conn.close();
    	 }catch(Exception e) {
    		 e.printStackTrace();
    	 }
    }
    // 거래 조회 (buyer_code)
    public ArrayList<ProjectDealDto> dealList(int buyer_code) {
    	ArrayList<ProjectDealDto> list = new ArrayList<ProjectDealDto>();
    	try {
    		Connection conn = getConnection();
    		String sql = "SELECT * FROM deal WHERE buyer_code = ? ORDER BY deal_date DESC";
    		PreparedStatement pstmt = conn.prepareStatement(sql);
    		pstmt.setInt(1, buyer_code);
    		ResultSet rs=pstmt.executeQuery();
	        while (rs.next()) {
	            ProjectDealDto dto=new ProjectDealDto();
	            dto.setDeal_code(rs.getInt("deal_code"));
	            dto.setBuyer_code(rs.getInt("buyer_code"));
	            dto.setBuyer_name2(rs.getString("buyer_name2"));
	            dto.setProduct_code(rs.getInt("product_code"));
	            dto.setMethod(rs.getString("method"));
	            dto.setDeal_date(rs.getTimestamp("deal_date"));
	            dto.setSeller_code(rs.getInt("seller_code"));
	            dto.setSeller_name2(rs.getString("seller_name2"));
	            list.add(dto);
	        }    		
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return list;
    }
 // 거래 조회 (seller_code)
    public ArrayList<ProjectDealDto> sellList(int seller_code) {
    	ArrayList<ProjectDealDto> list = new ArrayList<ProjectDealDto>();
    	try {
    		Connection conn = getConnection();
    		String sql = "SELECT * FROM deal WHERE seller_code = ? ORDER BY deal_date DESC";
    		PreparedStatement pstmt = conn.prepareStatement(sql);
    		pstmt.setInt(1, seller_code);
    		ResultSet rs=pstmt.executeQuery();
	        while (rs.next()) {
	            ProjectDealDto dto=new ProjectDealDto();
	            dto.setDeal_code(rs.getInt("deal_code"));
	            dto.setBuyer_code(rs.getInt("buyer_code"));
	            dto.setBuyer_name2(rs.getString("buyer_name2"));
	            dto.setProduct_code(rs.getInt("product_code"));
	            dto.setMethod(rs.getString("method"));
	            dto.setDeal_date(rs.getTimestamp("deal_date"));
	            dto.setSeller_code(rs.getInt("seller_code"));
	            dto.setSeller_name2(rs.getString("seller_name2"));
	            list.add(dto);
	        }    		
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return list;
    }
    //리뷰 여부 확인   
    public List<ProjectDealDto> selectDealListByBuyer(int buyerCode) {
        List<ProjectDealDto> list = new ArrayList<>();
        String sql = "SELECT d.*, " +
                     "EXISTS (SELECT 1 FROM review r WHERE r.deal_code = d.deal_code) AS reviewExists " +
                     "FROM deal d WHERE d.buyer_code = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, buyerCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProjectDealDto dto = new ProjectDealDto();
                    dto.setDeal_code(rs.getInt("deal_code"));
                    dto.setProduct_code(rs.getInt("product_code"));
                    dto.setSeller_name2(rs.getString("seller_name2"));
                    dto.setBuyer_name2(rs.getString("buyer_name2"));
                    dto.setMethod(rs.getString("method"));
                    dto.setDeal_date(rs.getDate("deal_date"));
                    dto.setReviewExists(rs.getBoolean("reviewExists"));  // 필드 추가 필요

                    list.add(dto);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public ProjectProductDto selectProduct(int product_code) {
    	ProjectProductDto productdto=new ProjectProductDto();
    	try {
    		Connection conn=getConnection();
    		String sql="select * from product where product_code=?";
    		PreparedStatement pstmt=conn.prepareStatement(sql);
    		pstmt.setInt(1, product_code);
    		ResultSet rs=pstmt.executeQuery();
            if (rs.next()) {
                productdto.setProduct_code(rs.getInt("product_code"));
                productdto.setSeller_code(rs.getInt("seller_code"));
                productdto.setSeller_name2(rs.getString("seller_name2"));
                productdto.setProduct_name(rs.getString("product_name"));
                productdto.setProduct_img(rs.getString("product_img"));
                productdto.setPrice(rs.getString("price"));
                productdto.setRegion(rs.getString("region"));
                productdto.setPreg_date(rs.getDate("preg_date"));
                productdto.setDescription(rs.getString("description"));
                productdto.setHit(rs.getInt("hit"));
                productdto.setLikes(rs.getInt("likes"));
                productdto.setStatus(rs.getString("status"));
                productdto.setUrl(rs.getString("url"));
                productdto.setCategory(rs.getString("category"));
            }
            rs.close();
            pstmt.close();
            conn.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return productdto;
    }
}
