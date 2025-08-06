package project.com.dto;

import java.util.Date;

public class ProjectDealDto {
    private int deal_code;
    private int buyer_code;
    private String buyer_name2;
    private int product_code;
    private String method;
    private Date deal_date;
    private int seller_code;
    private String seller_name2;
    private boolean reviewExists;
    
	public boolean isReviewExists() {
		return reviewExists;
	}
	public void setReviewExists(boolean reviewExists) {
		this.reviewExists = reviewExists;
	}
	public int getDeal_code() {
		return deal_code;
	}
	public void setDeal_code(int deal_code) {
		this.deal_code = deal_code;
	}
	public int getBuyer_code() {
		return buyer_code;
	}
	public void setBuyer_code(int buyer_code) {
		this.buyer_code = buyer_code;
	}
	public String getBuyer_name2() {
		return buyer_name2;
	}
	public void setBuyer_name2(String buyer_name2) {
		this.buyer_name2 = buyer_name2;
	}
	public int getProduct_code() {
		return product_code;
	}
	public void setProduct_code(int product_code) {
		this.product_code = product_code;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public Date getDeal_date() {
		return deal_date;
	}
	public void setDeal_date(Date deal_date) {
		this.deal_date = deal_date;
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
    
    
}
