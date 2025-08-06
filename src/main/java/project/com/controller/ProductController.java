package project.com.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.oreilly.servlet.MultipartRequest;

import project.com.dto.ProjectProductDto;
import project.com.service.DealService;
import project.com.service.Pagination;
import project.com.service.ProductService;
import project.com.dto.ProjectReviewDto;
import project.com.dto.ProjectUserDto;
import project.com.service.ReviewService;

@WebServlet("/product/*")
public class ProductController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ProductService service = new ProductService();
    ReviewService reviewService = new ReviewService();  // 리뷰 서비스 객체 추가
    DealService dealService = new DealService();
    String saveDir = "C:\\fullstack\\workspace\\jsp1\\mainproject\\src\\main\\webapp\\img\\product";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String tmp = request.getParameter("page");
        int page = (tmp != null) ? Integer.parseInt(tmp) : 1;
        String pathInfo = request.getPathInfo();
        String view = "";

        if (pathInfo == null || pathInfo.equals("/*")) {
            ArrayList<ProjectProductDto> productList = service.getProductList(page);
            ArrayList<Pagination> pageList = service.getPagination(page);
            request.setAttribute("productList", productList);
            request.setAttribute("pageList", pageList);
            request.setAttribute("page", page);
            view = "/productProject/productList.jsp";

        } else if (pathInfo.equals("/productList.do")) {
            ArrayList<ProjectProductDto> productList = service.getProductList(page);
            ArrayList<Pagination> pageList = service.getPagination(page);
            ArrayList<ProjectProductDto> bestProductList = service.getTop9ByLikes();
            
            request.setAttribute("productList", productList);
            request.setAttribute("pageList", pageList);
            request.setAttribute("bestProductList", bestProductList);
            request.setAttribute("page", page);
            view = "/productProject/productList.jsp";

        } else if (pathInfo.equals("/productInsert.do")) {
            view = "/productProject/productInsert.jsp";

        } else if (pathInfo.equals("/productInsertOk.do")) {
            ProjectProductDto dto = writeProduct(request, response);
            service.insert(dto);
            view = "/product/productList.do";

        } else if (pathInfo.equals("/detail.do")) {
            int product_code = Integer.parseInt(request.getParameter("product_code"));

            // 찜에서 들어온 요청이 아니면 조회수 증가
            String from = request.getParameter("from");
            if (from == null || !from.equals("wish")) {
                service.HitUp(product_code);
            }

            ProjectProductDto productdto = service.getProduct(product_code, false);
            request.setAttribute("productdto", productdto);

            int seller_code = productdto.getSeller_code();
            ArrayList<ProjectReviewDto> reviewList = reviewService.select(seller_code);
            request.setAttribute("reviewList", reviewList);

            HttpSession session = request.getSession();
            ProjectUserDto loginUser = (ProjectUserDto) session.getAttribute("loginUser");

            boolean liked = false;
            if (loginUser != null) {
                int user_code = loginUser.getUser_code();
                liked = service.isWishExists(product_code, user_code);
            }
            
            ProjectProductDto dealList = dealService.selectProduct(Integer.parseInt(request.getParameter("product_code")));
            request.setAttribute("dealList", dealList);
            
            request.setAttribute("liked", liked);
            view = "/productProject/productDetail.jsp";
            
        } else if (pathInfo.equals("/update.do")) {
            int product_code = Integer.parseInt(request.getParameter("product_code"));
            ProjectProductDto productdto = service.getProduct(product_code, true);
            request.setAttribute("productdto", productdto);            
            view = "/productProject/productUpdate.jsp";

        } else if (pathInfo.equals("/updateOk.do")) {
            ProjectProductDto dto = updateProduct(request, response);
            service.Update(dto);
            view = "/product/detail.do?product_code=" + dto.getProduct_code();

        } else if (pathInfo.equals("/deleteOk.do")) {
            int product_code = Integer.parseInt(request.getParameter("product_code"));
            delPhoto(request.getParameter("product_img"));
            service.Delete(product_code);
            view = "/product/productList.do";

        }  else if (pathInfo.equals("/LikeUp.do")) {
            int product_code = Integer.parseInt(request.getParameter("product_code"));
            int user_code = Integer.parseInt(request.getParameter("user_code"));
            if (!service.isWishExists(product_code, user_code)) {
                service.LikeUp(product_code);
                service.upWishiList(product_code, user_code);
            }
            response.sendRedirect("/mainproject/product/detail.do?product_code=" + product_code + "&from=wish");
            return;
        } else if (pathInfo.equals("/LikeDown.do")) {
            int product_code = Integer.parseInt(request.getParameter("product_code"));
            int user_code = Integer.parseInt(request.getParameter("user_code"));
            if (service.isWishExists(product_code, user_code)) {
                service.LikeDown(product_code);
                service.deleteWishiList(product_code, user_code);
            }
            response.sendRedirect("/mainproject/product/detail.do?product_code=" + product_code + "&from=wish");
            return;
            
        } else if (pathInfo.equals("/searchList.do")) {
		    String keyword = request.getParameter("keyword");
		    ArrayList<ProjectProductDto> productList = service.getProductList(keyword);
		    request.setAttribute("productList", productList);
		    request.setAttribute("keyword", keyword);
		    view = "/productProject/productList.jsp";
        }else if(pathInfo.equals("/selectCategory.do")) {
    		int category_code=Integer.parseInt(request.getParameter("category_code"));
    		int region_code=Integer.parseInt(request.getParameter("region_code"));
    		boolean chkSel=false;
    		boolean chkFree=false;
    		if(request.getParameter("sellProduct")!=null) {
    			chkSel=true;
    		}
    		if(request.getParameter("freeProduct")!=null) {
    			chkFree=true;
    		}
    		
    		//가격
    		String price1="0";
    		String price2="1000000";
    		if(request.getParameter("price1")!="") {
    			price1=request.getParameter("price1");
    		}
    		
    		if(request.getParameter("price2")!="") {
    			price2=request.getParameter("price2");
    		}
        	ArrayList<ProjectProductDto> productList=service.selectCategory(category_code,region_code,chkSel,chkFree,price1,price2);
        	request.setAttribute("productList", productList);
        	view="/productProject/productList.jsp";
        }

        if (view != null) {
            request.getRequestDispatcher(view).forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    private ProjectProductDto updateProduct(HttpServletRequest request, HttpServletResponse response) {
        ProjectProductDto dto = new ProjectProductDto();
        try {
            MultipartRequest mul = new MultipartRequest(request, saveDir, 5 * 1024 * 1024, "utf-8");
            dto.setProduct_code(Integer.parseInt(mul.getParameter("product_code")));
            dto.setProduct_name(mul.getParameter("product_name"));
            dto.setCategory(mul.getParameter("category"));
            dto.setPrice(mul.getParameter("price"));
            dto.setDescription(mul.getParameter("description"));
            dto.setStatus(mul.getParameter("status"));

            String oldFilename = mul.getFilesystemName("product_img"); // 저장된 파일명
            String newFilename = "";

            if (oldFilename != null) {
                if (mul.getParameter("oldImg") != null) {
                    File oldImgFile = new File(saveDir + "//" + mul.getParameter("oldImg"));
                    if (oldImgFile.exists()) {
                        oldImgFile.delete();
                    }
                }

                int i = -1;
                i = oldFilename.lastIndexOf(".");
                String ext = oldFilename.substring(i); // 확장자
                String fname = oldFilename.substring(0, i); // 원래파일이름
                String now = new SimpleDateFormat("yyyyMMddHms").format(new java.util.Date());
                newFilename = fname + now + ext; // 변경될 파일명
                dto.setProduct_img(newFilename);
                File oldFile = new File(saveDir + "//" + oldFilename);
                File newFile = new File(saveDir + "//" + newFilename);
                oldFile.renameTo(newFile);
            } else {
                dto.setProduct_img(mul.getParameter("oldImg"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dto;
    }

    private ProjectProductDto writeProduct(HttpServletRequest request, HttpServletResponse response) {
        ProjectProductDto dto = new ProjectProductDto();
        try {
            MultipartRequest mul = new MultipartRequest(request, saveDir, 5 * 1024 * 1024, "utf-8");
            dto.setSeller_code(Integer.parseInt(mul.getParameter("seller_code")));
            dto.setSeller_name2(mul.getParameter("seller_name2"));
            dto.setProduct_name(mul.getParameter("product_name"));
            dto.setPrice(mul.getParameter("price"));
            dto.setRegion(mul.getParameter("region"));
            dto.setDescription(mul.getParameter("description"));
            dto.setStatus(mul.getParameter("status"));
            dto.setUrl(mul.getParameter("url"));
            dto.setCategory(mul.getParameter("category"));
            
            String oldFilename = mul.getFilesystemName("product_img"); // 저장된 파일명
            String newFilename = "";
            if (oldFilename != null) {
                int i = -1;
                i = oldFilename.lastIndexOf(".");
                String ext = oldFilename.substring(i); // 확장자
                String fname = oldFilename.substring(0, i); // 원래파일이름
                String now = new SimpleDateFormat("yyyyMMddHms").format(new java.util.Date());
                newFilename = fname + now + ext; // 변경될 파일명
                dto.setProduct_img(newFilename);
                File oldFile = new File(saveDir + "//" + oldFilename);
                File newFile = new File(saveDir + "//" + newFilename);
                oldFile.renameTo(newFile);
            } else {
                dto.setProduct_img("");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dto;
    }

    private void delPhoto(String product_img) {
        if (product_img == null) {
            return;
        }
        File oldFile = new File(saveDir + "//" + product_img);
        if (oldFile.exists()) {
            oldFile.delete();
        }
    }

    
}
