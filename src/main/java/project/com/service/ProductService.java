package project.com.service;

import java.util.ArrayList;

import project.com.dao.ProductDao;
import project.com.dto.ProjectProductDto;

public class ProductService {
	ProductDao dao=new ProductDao();
	int listSize=2;			//한 페이지에 표시할 데이터 갯수
	int paginationSize=3;	//한 화면에 표시할 페이지 링크 수
	
	public ArrayList<ProjectProductDto> selectCategory(int category_code, int region_code, boolean chkSel, boolean chkFree,String price1,String price2) {
		String category=null;
		String region=null;
		switch(category_code) {
			case 1:category="디지털기기";break;
			case 2:category="생활가전";break;
			case 3:category="가구/인테리어";break;
			case 4:category="생활/주방";break;
			case 5:category="유아동";break;
			case 6:category="유아도서";break;
			case 7:category="여성의류";break;
			case 8:category="여성잡화";break;
			case 9:category="남성패션/잡화";break;
			case 10:category="뷰티/미용";break;
			case 11:category="스포츠/레저";break;
			case 12:category="취미/게임/음반";break;
			case 13:category="도서";break;
			case 14:category="티켓/교환권";break;
			case 15:category="가공식품";break;
			case 16:category="건강기능식품";break;
			case 17:category="반려동물용품";break;
			case 18:category="식물";break;
			case 19:category="기타 중고물품";break;
		}
		switch(region_code) {
			case 1:region="서울특별시";break;
			case 2:region="대구광역시";break;
			case 3:region="부산광역시";break;
			case 4:region="대전광역시";break;
			case 5:region="광주광역시";break;
			case 6:region="경기도";break;
			case 7:region="강원도";break;
			case 8:region="전라도";break;
			case 9:region="충청도";break;
			case 10:region="경상도";break;
			case 11:region="제주도";break; 
		}
		return dao.selectCategory(category,region,chkSel,chkFree,price1,price2);
	}
	
	
	public void Delete(int product_code) {
		dao.delete(product_code);
	}

	public void Update(ProjectProductDto dto) {
	      dao.update(dto);
	   }

	public void HitUp(int product_code) {
		dao.HitUp(product_code);
	}
	
	public void updateStatus(int product_code) {
		dao.updateStatus(product_code);
	}
	
	public void LikeUp(int product_code) {
		dao.likeUp(product_code);
	}
	public void LikeDown(int product_code) {
		dao.likeDown(product_code);
	}
	public void upWishiList(int product_code, int user_code) {
		dao.upWishiList(product_code, user_code);
	}
	public void deleteWishiList(int product_code, int user_code) {
		dao.deleteWishiList(product_code, user_code);
	}
	
    public ProjectProductDto getProduct(int product_code, boolean isBr) {
    	ProjectProductDto productDto=dao.getProduct(product_code);
    	if (!isBr) {  //<br>태그를 만들경우만 수행
			productDto.setDescription(productDto.getDescription().replace("\n","<br>"));
		}
        return productDto; 
    }
	
    public void insert(ProjectProductDto dto) {
        dao.insert(dto);
    }
	
	public ArrayList<Pagination> getPagination(int pageNo){
		ArrayList<Pagination> pageList=new ArrayList<Pagination>();
		int numProducts=dao.getCountProduct();
		int numPages=(int)(Math.ceil((double)numProducts/listSize));
		
		int firstLink=((pageNo-1)/paginationSize)*paginationSize+1;
		int lastLink=firstLink+paginationSize-1;
		if(lastLink>numPages) {
			lastLink=numPages;
		}
		//이전
		if(firstLink>1) {
			pageList.add(new Pagination("<이전",firstLink-paginationSize,false));
		}
		
		for(int i=firstLink;i<=lastLink;i++) {
			pageList.add(new Pagination(i+"",i,i==pageNo));
		}
		//다음
		if(lastLink<numPages) {
			pageList.add(new Pagination("다음>",lastLink+1,false));
		}
		return pageList;
	}
	
	public ArrayList<ProjectProductDto> getProductList(int pageNo){
        System.out.println("pageNo: " + pageNo);
        if (dao == null) {
            System.out.println("⚠ DAO가 null입니다!");
        } else {
            ArrayList<ProjectProductDto> list = dao.selectAll();
            if (list == null) {
                System.out.println("⚠ selectAll()이 null을 반환함");
            } else {
                System.out.println("✅ DAO 정상, 데이터 개수: " + list.size());
            }
            return list; // 이 부분이 기존의 return dao.selectAll()
        }
        return null; // dao가 null일 경우
    }
	
	public ArrayList<ProjectProductDto> getProductList(String keyword){
        if (dao == null) {
            System.out.println("⚠ DAO가 null입니다!");
        } else {
            ArrayList<ProjectProductDto> list = dao.selectAll(keyword);
            if (list == null) {
                System.out.println("⚠ selectAll()이 null을 반환함");
            } else {
                System.out.println("✅ DAO 정상, 데이터 개수: " + list.size());
            }
            return list; // 이 부분이 기존의 return dao.selectAll()
        }
        return null; // dao가 null일 경우
    }

	public boolean isWishExists(int product_code, int user_code) {
		  return dao.isWishExists(product_code, user_code);
	}

	public ArrayList<ProjectProductDto> getTop9ByLikes() {
    	return dao.selectTop9ByLikes();
	}
}
