package project.com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import project.com.dto.ProjectProductDto;

public class ProductDao {
    private Connection getConnection() throws Exception {
        String driverName="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://10.32.11.226/project";
        String username="summer";
        String pw="1234";
        Class.forName(driverName);
        return DriverManager.getConnection(url, username, pw);
    }
  
    // 카테고리/지역으로 select
    public ArrayList<ProjectProductDto> selectCategory(String category,String region,boolean chkSel,boolean chkFree, String price1,String price2) {
    	ArrayList<ProjectProductDto> productList=new ArrayList<ProjectProductDto>(); 
    	try {
    		Connection conn=getConnection();
    		String sql="select * from product where 1=1";
    			if (category!=null) {
    		        sql+=" and category=?";
    		    }
    		    if (region!=null) {
    		        sql+= " and region=?";
    		    }
    	        if (chkSel && chkFree) {
    	            sql+=" AND (status = '판매중' OR status = '나눔')";
    	        } else if (chkSel) {
    	            sql+=" AND status = '판매중'";
    	        } else if (chkFree) {
    	            sql+=" AND status = '나눔'";
    	        }
    		    if(price1!=null && price2!=null) {
    		    	sql+=" and price between ? and ?";
    		    }
    		PreparedStatement pstmt=conn.prepareStatement(sql);
            int index=1;
            if(category!=null) {
                pstmt.setString(index++, category);
            }
            if(region!=null) {
                pstmt.setString(index++, region);
            }
            if(price1!=null && price2!=null) {
            	pstmt.setInt(index++, Integer.parseInt(price1));
            	pstmt.setInt(index++, Integer.parseInt(price2));
            }
    		ResultSet rs=pstmt.executeQuery();
    		while(rs.next()) {
    		   ProjectProductDto dto=new ProjectProductDto();
 			   dto.setProduct_code(rs.getInt("product_code"));
 			   dto.setSeller_code(rs.getInt("seller_code"));
 			   dto.setSeller_name2(rs.getString("seller_name2"));
 			   dto.setProduct_name(rs.getString("product_name"));
 			   dto.setProduct_img(rs.getString("product_img"));
 			   dto.setPrice(rs.getString("price"));
 			   dto.setRegion(rs.getString("region"));
 			   dto.setDescription(rs.getString("description"));
 			   dto.setHit(rs.getInt("hit"));
 			   dto.setLikes(rs.getInt("likes"));
 			   dto.setStatus(rs.getString("status"));
 			   dto.setUrl(rs.getString("url"));
 			   dto.setCategory(rs.getString("category"));
 			   productList.add(dto);
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return productList;
    }
    
    
    //deal코드 product_code select
    public void updateStatus(int product_code) {
    	try {
 		   Connection conn=getConnection();
 		   String sql="select * from deal where product_code=?";
 		   PreparedStatement pstmt=conn.prepareStatement(sql);
 		   pstmt.setInt(1, product_code);
 		   ResultSet rs=pstmt.executeQuery();
 		   if(rs.next()) {
 			  sql="update product set status='판매완료' where product_code=?";
 			  pstmt=conn.prepareStatement(sql);
 			  pstmt.setInt(1, product_code);
 			  pstmt.executeUpdate();
 		   }
 		   rs.close();
 		   pstmt.close();
 		   conn.close();
 	   }catch(Exception e) {
 		   e.printStackTrace();
 	   }
    }
    
    //검색
   public ArrayList<ProjectProductDto> selectAll(String keyword){
	   System.out.println(keyword);
	   ArrayList<ProjectProductDto> productList=new ArrayList<ProjectProductDto>(); 
	   try {
		   Connection conn=getConnection();
		   String sql="select * from product where product_name like concat('%',?,'%') order by product_code desc";
		   PreparedStatement pstmt=conn.prepareStatement(sql);
		   pstmt.setString(1, keyword);
		   ResultSet rs=pstmt.executeQuery();
		   while(rs.next()) {
			   ProjectProductDto dto=new ProjectProductDto();
			   dto.setProduct_code(rs.getInt("product_code"));
			   dto.setSeller_code(rs.getInt("seller_code"));
			   dto.setSeller_name2(rs.getString("seller_name2"));
			   dto.setProduct_name(rs.getString("product_name"));
			   dto.setProduct_img(rs.getString("product_img"));
			   dto.setPrice(rs.getString("price"));
			   dto.setRegion(rs.getString("region"));
			   dto.setDescription(rs.getString("description"));
			   dto.setHit(rs.getInt("hit"));
			   dto.setLikes(rs.getInt("likes"));
			   dto.setStatus(rs.getString("status"));
			   dto.setUrl(rs.getString("url"));
			   dto.setCategory(rs.getString("category"));
			   productList.add(dto);
		   }
		   rs.close();
		   pstmt.close();
		   conn.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   return productList;
   }
    //찜하기 
    public void upWishiList(int product_code,int user_code) {
    	String sql="insert into wishList values (?,?)";
    	try {
			Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, product_code);
			pstmt.setInt(2, user_code);
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    //찜하기 취소
    public void deleteWishiList(int product_code,int user_code) {
    	String sql="delete from wishList where product_code=? and user_code = ?";
    	try {
			Connection conn = getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, product_code);
			pstmt.setInt(2, user_code);
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    //찜 여부
    public boolean isWishExists(int product_code, int user_code) {
        String sql = "SELECT COUNT(*) FROM wishList WHERE product_code=? AND user_code=?";
        boolean exists = false;
        try {
            Connection conn = getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, product_code);
            pstmt.setInt(2, user_code);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                exists = rs.getInt(1) > 0;
            }
            rs.close();
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }
    
    //삭제
    public void delete(int product_code) {
    	try {
	    	Connection conn=getConnection();
		    String sql="delete from product where product_code = ?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setInt(1, product_code);			
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }    
    
    
//조회수 증가
    
    public void HitUp(int product_code) {
    	try {
	    	Connection conn=getConnection();
		    String sql="update product set hit=hit+1 where product_code=?";
			PreparedStatement pstmt=conn.prepareStatement(sql);
			pstmt.setInt(1, product_code);			
			pstmt.executeUpdate();
			pstmt.close();
			conn.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    
 // 좋아요 증가
    public void likeUp(int product_code) {
        String sql="UPDATE product SET likes=likes + 1 WHERE product_code=?";
        try {
        	Connection conn = getConnection();
        	PreparedStatement pstmt = conn.prepareStatement(sql);
        	pstmt.setInt(1, product_code);
        	pstmt.executeUpdate();
        	pstmt.close();
        	conn.close();
        }catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    // 좋아요 감소
    public void likeDown(int product_code) {
        String sql="UPDATE product SET likes=likes - 1 WHERE product_code=?";
        try {
        	Connection conn = getConnection();
        	PreparedStatement pstmt = conn.prepareStatement(sql);
        	pstmt.setInt(1, product_code);
        	pstmt.executeUpdate();
        	pstmt.close();
        	conn.close();
        }catch(Exception e) {
            e.printStackTrace();
        }    	
    }
    
    
    public ProjectProductDto getProduct(int product_code) {
    	ProjectProductDto productdto=new ProjectProductDto();
    	try {
    	    Connection conn=getConnection();
    	    
    	   	String sql = "SELECT * FROM product WHERE product_code = ?";
    	   	PreparedStatement pstmt=conn.prepareStatement(sql);
            pstmt.setInt(1, product_code);
            ResultSet rs = pstmt.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return productdto;
    }
    
    public void update(ProjectProductDto dto) {
        try {
           Connection conn=getConnection();
             String sql="update product set product_name=?,product_img=?,category=?,price=?,description=?,status=? WHERE product_code = ?";
             PreparedStatement pstmt=conn.prepareStatement(sql);
             pstmt.setString(1, dto.getProduct_name());
             pstmt.setString(2, dto.getProduct_img());
             pstmt.setString(3, dto.getCategory());
             pstmt.setString(4, dto.getPrice());
             pstmt.setString(5, dto.getDescription());
             pstmt.setString(6, dto.getStatus());
             pstmt.setInt(7, dto.getProduct_code());
             pstmt.executeUpdate();
             pstmt.close();
             conn.close();
        }catch(Exception e) {
           e.printStackTrace();
        }
     }
    
	   public void insert(ProjectProductDto dto) {
		   try {
			   Connection conn=getConnection();
			   String sql="insert into product (seller_code, seller_name2,product_name,product_img,price,region,description,status,url,category) values (?,?,?,?,?,?,?,?,?,?)";
			   PreparedStatement pstmt=conn.prepareStatement(sql);
			   pstmt.setInt(1, dto.getSeller_code());
			   pstmt.setString(2, dto.getSeller_name2());
			   pstmt.setString(3, dto.getProduct_name());
			   pstmt.setString(4, dto.getProduct_img());
			   pstmt.setString(5, dto.getPrice());
			   pstmt.setString(6, dto.getRegion());
			   pstmt.setString(7, dto.getDescription());
			   pstmt.setString(8, dto.getStatus());
			   pstmt.setString(9, dto.getUrl());
			   pstmt.setString(10, dto.getCategory());
			   pstmt.executeUpdate();
			   pstmt.close();
			   conn.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
	   }
	   
	   public ArrayList<ProjectProductDto> selectAll(){
		   ArrayList<ProjectProductDto> productList=new ArrayList<ProjectProductDto>(); 
		   try {
			   Connection conn=getConnection();
			   String sql="select * from product order by product_code desc";
			   PreparedStatement pstmt=conn.prepareStatement(sql);
			   ResultSet rs=pstmt.executeQuery();
			   while(rs.next()) {
				   ProjectProductDto dto=new ProjectProductDto();
				   dto.setProduct_code(rs.getInt("product_code"));
				   dto.setSeller_code(rs.getInt("seller_code"));
				   dto.setSeller_name2(rs.getString("seller_name2"));
				   dto.setProduct_name(rs.getString("product_name"));
				   dto.setProduct_img(rs.getString("product_img"));
				   dto.setPrice(rs.getString("price"));
				   dto.setRegion(rs.getString("region"));
				   dto.setPreg_date(rs.getDate("preg_date"));
				   dto.setDescription(rs.getString("description"));
				   dto.setHit(rs.getInt("hit"));
				   dto.setLikes(rs.getInt("likes"));
				   dto.setStatus(rs.getString("status"));
				   dto.setUrl(rs.getString("url"));
				   dto.setCategory(rs.getString("category"));
				   productList.add(dto);
			   }
			   rs.close();
			   pstmt.close();
			   conn.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
		   return productList;
	   }
	   
	   public ProjectProductDto select(int product_code) {
		   ProjectProductDto dto=new ProjectProductDto();
		   try {
			   Connection conn=getConnection();
			   String sql="select * from Product where product_code=?";
			   PreparedStatement pstmt=conn.prepareStatement(sql);
			   pstmt.setInt(1, dto.getProduct_code());
			   ResultSet rs=pstmt.executeQuery();
			   rs.next();
			   dto.setProduct_code(rs.getInt("product_code"));
			   dto.setSeller_code(rs.getInt("seller_code"));
			   dto.setSeller_name2(rs.getString("seller_name2"));
			   dto.setProduct_name(rs.getString("product_name"));
			   dto.setProduct_img(rs.getString("product_img"));
			   dto.setPrice(rs.getString("price"));
			   dto.setRegion(rs.getString("region"));
			   dto.setDescription(rs.getString("description"));
			   dto.setHit(rs.getInt("hit"));
			   dto.setLikes(rs.getInt("likes"));
			   dto.setStatus(rs.getString("status"));
			   dto.setUrl(rs.getString("url"));
			   dto.setCategory(rs.getString("category"));
			   rs.close();
			   pstmt.close();
			   conn.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
		   return dto;
	   }
	   
	   public int getCountProduct() {
		   int cnt=0;
		   try {
			   Connection conn=getConnection();
			   String sql="select count(*) cnt from product";
			   PreparedStatement pstmt=conn.prepareStatement(sql);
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
	   	//인기상품 9개
		public ArrayList<ProjectProductDto> selectTop9ByLikes() {
			ArrayList<ProjectProductDto> productList = new ArrayList<>();
			try {
				Connection conn = getConnection();
				
				String sql = "SELECT * FROM product where not status='판매완료' ORDER BY likes DESC LIMIT 9";
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery();
				
				while (rs.next()) {
					ProjectProductDto dto = new ProjectProductDto();
					dto.setProduct_code(rs.getInt("product_code"));
					dto.setSeller_code(rs.getInt("seller_code"));
					dto.setSeller_name2(rs.getString("seller_name2"));
					dto.setProduct_name(rs.getString("product_name"));
					dto.setProduct_img(rs.getString("product_img"));
					dto.setPrice(rs.getString("price"));
					dto.setRegion(rs.getString("region"));
					dto.setPreg_date(rs.getDate("preg_date"));
					dto.setDescription(rs.getString("description"));
					dto.setHit(rs.getInt("hit"));
					dto.setLikes(rs.getInt("likes"));
					dto.setStatus(rs.getString("status"));
					dto.setUrl(rs.getString("url"));
					dto.setCategory(rs.getString("category"));
					productList.add(dto);
				}
				rs.close();
				pstmt.close();
				conn.close();
			} catch(Exception e) {
				e.printStackTrace();
			}
		return productList;
		}
}
