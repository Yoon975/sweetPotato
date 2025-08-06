package project.com.dto;

import java.util.Date;

public class ProjectReviewDto {
    private int deal_code;
    private int seller_code;
    private String seller_name2;
    private int product_code;
    private String buyer_name2;
    private String review_img;
    private String content;
    private int rating;
    private Date created_at;
	public int getDeal_code() {
		return deal_code;
	}
	public void setDeal_code(int deal_code) {
		this.deal_code = deal_code;
	}
	public int getSeller_code() {
		return seller_code;
	}
	public void setSeller_code(int seller_code) {
		this.seller_code = seller_code;
	}
	public String getSeller_name2() {
		return seller_name2;
	}
	public void setSeller_name2(String seller_name2) {
		this.seller_name2 = seller_name2;
	}
	public int getProduct_code() {
		return product_code;
	}
	public void setProduct_code(int product_code) {
		this.product_code = product_code;
	}
	public String getBuyer_name2() {
		return buyer_name2;
	}
	public void setBuyer_name2(String buyer_name2) {
		this.buyer_name2 = buyer_name2;
	}
	public String getReview_img() {
		return review_img;
	}
	public void setReview_img(String review_img) {
		this.review_img = review_img;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public Date getCreated_at() {
		return created_at;
	}
	public void setCreated_at(Date created_at) {
		this.created_at = created_at;
	}
    
    
}
