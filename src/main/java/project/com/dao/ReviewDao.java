package project.com.dao;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import project.com.dto.ProjectDealDto;
import project.com.dto.ProjectReviewDto;

public class ReviewDao {
	String saveDir="C:\\fullstack\\workspace\\jsp1\\mainproject\\src\\main\\webapp\\img\\review";
    private Connection getConnection() throws Exception {
        String driverName="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://10.32.11.226/project";
        String username="summer";
        String pw="1234";
        Class.forName(driverName);
        return DriverManager.getConnection(url, username, pw);
    }
    //deal_code 조회
    public ProjectDealDto selectDeal(int deal_code) {
    	ProjectDealDto dto=new ProjectDealDto();
    	try {
    		Connection conn=getConnection();
    		String sql="select * from deal where deal_code=?";
    		PreparedStatement pstmt=conn.prepareStatement(sql);
    		pstmt.setInt(1, deal_code);
    		ResultSet rs=pstmt.executeQuery();
	        if(rs.next()) {
	            dto.setDeal_code(rs.getInt("deal_code"));
	            dto.setBuyer_code(rs.getInt("buyer_code"));
	            dto.setBuyer_name2(rs.getString("buyer_name2"));
	            dto.setProduct_code(rs.getInt("product_code"));
	            dto.setMethod(rs.getString("method"));
	            dto.setDeal_date(rs.getTimestamp("deal_date"));
	            dto.setSeller_code(rs.getInt("seller_code"));
	            dto.setSeller_name2(rs.getString("seller_name2"));
	        }  
    		pstmt.close();
    		conn.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	
    	
    	return dto;
    }
    

    // 특정 유저에 대한 리뷰 목록 조회
    public ArrayList<ProjectReviewDto> select(int seller_code) {
        ArrayList<ProjectReviewDto> reviewList = new ArrayList<>();
        try {
        	Connection conn = getConnection();
        	String sql = "SELECT * FROM review WHERE seller_code=? ORDER BY created_at DESC";
        	PreparedStatement pstmt=conn.prepareStatement(sql);
        	pstmt.setInt(1, seller_code);
        	ResultSet rs=pstmt.executeQuery();
            while (rs.next()) {
                ProjectReviewDto dto = new ProjectReviewDto();
                dto.setDeal_code(rs.getInt("deal_code"));
                dto.setSeller_code(rs.getInt("seller_code"));
                dto.setSeller_name2(rs.getString("seller_name2"));
                dto.setProduct_code(rs.getInt("product_code"));
                dto.setBuyer_name2(rs.getString("buyer_name2"));
                dto.setReview_img(rs.getString("review_img"));
                dto.setContent(rs.getString("content"));
                dto.setRating(rs.getInt("rating"));
                dto.setCreated_at(rs.getTimestamp("created_at"));
                reviewList.add(dto);        	
        	}
            rs.close();
            pstmt.close();
            conn.close();
        }catch (Exception e) {
            e.printStackTrace();
        }
        return reviewList;
    }
    
    // 리뷰 등록
    public void insert(ProjectReviewDto reviewDto) {
    	try {
    		Connection conn=getConnection();
    		String sql="insert into review (deal_code,seller_code,seller_name2,product_code,buyer_name2,review_img,content,rating) values (?,?,?,?,?,?,?,?)";
    		PreparedStatement pstmt=conn.prepareStatement(sql);
    		pstmt.setInt(1, reviewDto.getDeal_code());
    		pstmt.setInt(2, reviewDto.getSeller_code());
    		pstmt.setString(3, reviewDto.getSeller_name2());
    		pstmt.setInt(4, reviewDto.getProduct_code());
    		pstmt.setString(5, reviewDto.getBuyer_name2());
    		pstmt.setString(6, reviewDto.getReview_img());
    		pstmt.setString(7, reviewDto.getContent());
    		pstmt.setInt(8, reviewDto.getRating());
    		pstmt.executeUpdate();
    		pstmt.close();
    		conn.close();
    	}catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // 리뷰 삭제
    public void deleteReview(int deal_code) {
        try {
        	Connection conn = getConnection();
        	String sql="select * from review where deal_code=?";
        	PreparedStatement pstmt = conn.prepareStatement(sql);
        	pstmt.setInt(1, deal_code);
        	ResultSet rs=pstmt.executeQuery();
        	if(rs.next()) {
        		String review_img=rs.getString("review_img");
        		if(review_img!=null) {
        			File imgFile=new File(saveDir+"//"+review_img);
        			if(imgFile.exists())
        				imgFile.delete();
        		}
        	}
        	sql="DELETE FROM review WHERE deal_code = ?";
        	pstmt = conn.prepareStatement(sql);
        	pstmt.setInt(1, deal_code);
        	pstmt.executeUpdate();
        	pstmt.close();
        	conn.close();
        }catch (Exception e) {
                 e.printStackTrace();
        }
    }
    // 리뷰 수정
    public void updateReview(ProjectReviewDto dto) {
        String sql = "UPDATE review SET content = ?, rating = ?, review_img = ?, created_at = NOW() WHERE deal_code = ?";
        try {
            Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, dto.getContent());
            pstmt.setInt(2, dto.getRating());
            pstmt.setString(3, dto.getReview_img());
            pstmt.setInt(4, dto.getDeal_code());
            pstmt.executeUpdate();        	
        	pstmt.close();
        	conn.close();
        }catch (Exception e) {
        	e.printStackTrace();
        }
    }
    
    // deal에 대한 리뷰 목록 조회
    public ProjectReviewDto selectByDeal_code(int deal_code) {
        ProjectReviewDto dto = new ProjectReviewDto();
        try {
        	Connection conn = getConnection();
        	String sql = "SELECT * FROM review WHERE deal_code=?";
        	PreparedStatement pstmt=conn.prepareStatement(sql);
        	pstmt.setInt(1, deal_code);
        	ResultSet rs=pstmt.executeQuery();
            if (rs.next()) {
                dto.setDeal_code(rs.getInt("deal_code"));
                dto.setSeller_code(rs.getInt("seller_code"));
                dto.setSeller_name2(rs.getString("seller_name2"));
                dto.setProduct_code(rs.getInt("product_code"));
                dto.setBuyer_name2(rs.getString("buyer_name2"));
                dto.setReview_img(rs.getString("review_img"));
                dto.setContent(rs.getString("content"));
                dto.setRating(rs.getInt("rating"));
                dto.setCreated_at(rs.getTimestamp("created_at"));      	
        	}
            rs.close();
            pstmt.close();
            conn.close();
        }catch (Exception e) {
            e.printStackTrace();
        }
        return dto;
    }
}
