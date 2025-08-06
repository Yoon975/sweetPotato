package project.com.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import project.com.dto.ProjectDealDto;
import project.com.dto.ProjectProductDto;
import project.com.service.DealService;
import project.com.service.ProductService;

@WebServlet("/deal/*")
public class DealController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String pathInfo=request.getPathInfo();
		String view="";
		DealService service=new DealService();
		if(pathInfo==null || pathInfo.equals("/*")){
			view = "/main.jsp";
		}else if(pathInfo.equals("/dealInsert.do")) {
			int product_code = Integer.parseInt(request.getParameter("product_code"));
			ProjectProductDto dto=service.selectProduct(product_code);
			request.setAttribute("dto", dto);
			view = "/dealProject/dealInsert.jsp";
		}else if (pathInfo.equals("/dealInsertOk.do")) {
	          ProjectDealDto dealDto = new ProjectDealDto();
	          ProductService productService = new ProductService();
	          dealDto.setBuyer_code(Integer.parseInt(request.getParameter("buyer_code")));
	          dealDto.setBuyer_name2(request.getParameter("buyer_name2"));
	          dealDto.setProduct_code(Integer.parseInt(request.getParameter("product_code")));
	          dealDto.setMethod(request.getParameter("method"));
	          dealDto.setSeller_code(Integer.parseInt(request.getParameter("seller_code")));
	          dealDto.setSeller_name2(request.getParameter("seller_name2"));

	          service.insertDeal(dealDto);
	          productService.updateStatus(dealDto.getProduct_code());

	          view = "/dealProject/dealSuccess.jsp";  // 성공 페이지로 포워딩
	          request.getRequestDispatcher(view).forward(request, response);
	          return;  // 포워딩 후 메서드 종료 필수!
		}else if (pathInfo.equals("/dealList.do")) {
			int buyer_code = Integer.parseInt(request.getParameter("user_code"));
		    ArrayList<ProjectDealDto> dealList = service.selectDealListByBuyer(buyer_code);
			ArrayList<ProjectDealDto> sellList=service.sellList(Integer.parseInt(request.getParameter("user_code")));		
			request.setAttribute("dealList", dealList);
			request.setAttribute("sellList", sellList);
			view="/dealProject/dealList.jsp";
		}else if(pathInfo.equals("/dealFalse.do")) {
	         view="/dealProject/dealFalse.jsp";
	    }
		
		if (view != null) {
		    request.getRequestDispatcher(view).forward(request, response);
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
