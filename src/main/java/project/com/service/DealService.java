package project.com.service;

import java.util.ArrayList;

import project.com.dao.DealDao;
import project.com.dto.ProjectDealDto;
import project.com.dto.ProjectProductDto;
public class DealService {
   private DealDao dao = new DealDao();

    public void insertDeal(ProjectDealDto dto) {
        dao.insertDeal(dto);
    }
    public ArrayList<ProjectDealDto> dealList(int buyer_code) {
        return dao.dealList(buyer_code);
    }
    public ArrayList<ProjectDealDto> sellList(int seller_code) {
        return dao.sellList(seller_code);
    }    
    public ProjectProductDto selectProduct(int product_code) {
    	return dao.selectProduct(product_code);
    }

    public ArrayList<ProjectDealDto> selectDealListByBuyer(int buyer_code) {
        return (ArrayList<ProjectDealDto>) dao.selectDealListByBuyer(buyer_code);
     }
}
