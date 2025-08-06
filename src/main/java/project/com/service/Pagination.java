package project.com.service;

public class Pagination {
	private String display;   //표시 내용
	private int pageNo;       //페이지 번호
	private boolean curPage;  //현재 페이지 여부
	
	public Pagination(String display,int pageNo, boolean curPage) {
		this.display=display;
		this.pageNo=pageNo;
		this.curPage=curPage;
	}

	public String getDisplay() {
		return display;
	}

	public void setDisplay(String display) {
		this.display = display;
	}

	public int getPageNo() {
		return pageNo;
	}

	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	public boolean isCurPage() {
		return curPage;
	}

	public void setCurPage(boolean curPage) {
		this.curPage = curPage;
	}
	
	
}
