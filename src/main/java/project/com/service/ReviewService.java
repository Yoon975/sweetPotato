package project.com.service;

import java.util.ArrayList;

import project.com.dao.ReviewDao;
import project.com.dto.ProjectDealDto;
import project.com.dto.ProjectReviewDto;

public class ReviewService {
    private ReviewDao dao=new ReviewDao(); 
    
    public void insert(ProjectReviewDto projectReviewDto) {
    	dao.insert(projectReviewDto);
    }
    public void update(ProjectReviewDto dto) {
    	dao.updateReview(dto);
    }
    public void delete(int deal_code) {
    	dao.deleteReview(deal_code);
    }
    public ProjectReviewDto selectByDeal(int deal_code) {
        return dao.selectByDeal_code(deal_code);
    }
    public ProjectDealDto selectDeal(int deal_code) {
    	return dao.selectDeal(deal_code);
    }
    
    //조회
    public ArrayList<ProjectReviewDto> select(int product_code) {
        ArrayList<ProjectReviewDto> reviewList = dao.select(product_code);
        return reviewList;
    }
//    public ArrayList<ProjectReviewDto> select(int product_code) {
//        ArrayList<ProjectReviewDto> reviewList = dao.select(product_code);
//        ArrayList<ProjectReviewDto> updatedList = new ArrayList<>(); // 새로운 리스트 준비
//        for (ProjectReviewDto dto : reviewList) {
//            if (dto.getContent().contains("\n")) {
//                dto.setContent(dto.getContent().replace("\n", "<br>"));
//            }
//            updatedList.add(dto);
//        }
//        return updatedList;
//    }
	
}