package project.com.dto;

import java.util.Date;

public class ProjectProductDto {
    private int product_code;
    private int seller_code;
    private String seller_name2;
    private String product_name;
    private String product_img;
    private String price;
    private String region;
    private Date preg_date;
    private String description;
    private int hit;
    private int likes;
    private String status;
    private String url;
    private String category;
	public int getProduct_code() {
		return product_code;
	}
	
	public String getFormattedDescription() {
	    if (description != null) {
	        return description.replaceAll("\n", "<br/>");
	    }
	    return description;
	}
	
	public void setProduct_code(int product_code) {
		this.product_code = product_code;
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
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public String getProduct_img() {
		return product_img;
	}
	public void setProduct_img(String product_img) {
		this.product_img = product_img;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public Date getPreg_date() {
		return preg_date;
	}
	public void setPreg_date(Date preg_date) {
		this.preg_date = preg_date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getHit() {
		return hit;
	}
	public void setHit(int hit) {
		this.hit = hit;
	}
	public int getLikes() {
		return likes;
	}
	public void setLikes(int likes) {
		this.likes = likes;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
    
    
}
