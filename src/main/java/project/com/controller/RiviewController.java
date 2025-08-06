package project.com.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;

import project.com.service.ReviewService;

import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.oreilly.servlet.MultipartRequest;

import project.com.dto.ProjectReviewDto;
import project.com.dto.ProjectUserDto;

@WebServlet("/review/*")  // URL 패턴 설정
public class RiviewController extends HttpServlet {
   private static final long serialVersionUID = -6615945439226882939L;
   private ReviewService service;
   String saveDir="C:\\fullstack\\workspace\\jsp1\\mainproject\\src\\main\\webapp\\img\\review";
   
   public RiviewController() {
      super();
      service=new ReviewService();  // 서비스 객체 초기화
   }

   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      request.setCharacterEncoding("UTF-8");
      response.setContentType("text/html; charset=UTF-8");
      String pathInfo=request.getPathInfo();
      String view="";
      if(pathInfo == null || pathInfo.equals("/*")) {
         view="/main.jsp";
      }else if (pathInfo.equals("/reviewList.do")) {
         if(request.getParameter("seller_code")!=null) {
            int seller_code=Integer.parseInt(request.getParameter("seller_code"));
            ArrayList<ProjectReviewDto> reviewList = service.select(seller_code);
            request.setAttribute("reviewList", reviewList);
         }
         view = "/reviewProject/reviewList.jsp";
      }else if(pathInfo.equals("/reviewInsert.do")) {
         request.setAttribute("deal", service.selectDeal(Integer.parseInt(request.getParameter("deal_code"))));
         view="/reviewProject/reviewInsert.jsp";
      }else if(pathInfo.equals("/reviewInsertOk.do")) {
             ProjectReviewDto dto = writeReview(request, response);
                // 세션에서 로그인한 사용자 정보 꺼내기
                ProjectUserDto loginUser = (ProjectUserDto) request.getSession().getAttribute("loginUser");
                int buyerCode = loginUser.getUser_code();
                dto.setBuyer_name2(loginUser.getUser_name());
                service.insert(dto);
                // dealList.do로 이동 (buyer_code 포함)
                view = "/deal/dealList.do?user_code="+buyerCode;
         }else if(pathInfo.equals("/reviewUpdate.do")) {
         ProjectReviewDto dto=service.selectByDeal(Integer.parseInt(request.getParameter("deal_code")));
         request.setAttribute("dto", dto);
         view="/reviewProject/reviewUpdate.jsp";
      }else if(pathInfo.equals("/reviewUpdateOk.do")) {
         ProjectUserDto loginUser = (ProjectUserDto) request.getSession().getAttribute("loginUser");
         int user_code = loginUser.getUser_code();
         ProjectReviewDto dto=updateReview(request, response);
         service.update(dto);
         view="/deal/dealList.do?user_code="+user_code;
      }else if(pathInfo.equals("/reviewDelete.do")) {
         ProjectUserDto loginUser = (ProjectUserDto) request.getSession().getAttribute("loginUser");
         int user_code = loginUser.getUser_code();
         service.delete(Integer.parseInt(request.getParameter("deal_code")));
         view="/deal/dealList.do?user_code="+user_code;
      }

      request.getRequestDispatcher(view).forward(request, response);
   }

   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      doGet(request, response); // POST도 동일 처리
   }
   
   private ProjectReviewDto writeReview(HttpServletRequest request,HttpServletResponse response){
      ProjectReviewDto dto=new ProjectReviewDto();         
      try {
         MultipartRequest mul=new MultipartRequest(request,saveDir,5*1024*1024,"utf-8");
         dto.setDeal_code(Integer.parseInt(mul.getParameter("deal_code")));
         dto.setSeller_code(Integer.parseInt(mul.getParameter("seller_code")));
         dto.setSeller_name2(mul.getParameter("seller_name2"));
         dto.setProduct_code(Integer.parseInt(mul.getParameter("product_code")));
         dto.setRating(Integer.parseInt(mul.getParameter("rating")));
         dto.setContent(mul.getParameter("content"));
         String oldFilename=mul.getFilesystemName("review_img");  //저장된 파일명
         String newFilename="";
         if (oldFilename!=null) { 
            // 사진 파일명 변경         
            int i=-1;
            i=oldFilename.lastIndexOf(".");
            String ext=oldFilename.substring(i);   //확장자
            String fname=oldFilename.substring(0,i);  //원래파일이름
            String now=new SimpleDateFormat("yyyyMMddHms").format(new java.util.Date());
            newFilename=fname+now+ext;   //변경될 파일명
            dto.setReview_img(newFilename);
            File oldFile=new File(saveDir+"//"+oldFilename);
            File newFile=new File(saveDir+"//"+newFilename);
            oldFile.renameTo(newFile);         
         }else {
            dto.setReview_img("");
         }
      }catch(Exception e) {
         e.printStackTrace();
      }
      return dto;
   }
   
   private ProjectReviewDto updateReview(HttpServletRequest request,HttpServletResponse response){
      ProjectReviewDto dto=new ProjectReviewDto();         
      try {
         MultipartRequest mul=new MultipartRequest(request,saveDir,5*1024*1024,"utf-8");
         dto.setDeal_code(Integer.parseInt(mul.getParameter("deal_code")));
         dto.setRating(Integer.parseInt(mul.getParameter("rating")));
         dto.setContent(mul.getParameter("content"));
         String oldFilename=mul.getFilesystemName("review_img");  //저장된 파일명
         String newFilename="";
         if (oldFilename!=null) {
            //수정인 경우 이전 파일명 삭제
            if(mul.getParameter("oldImg")!=null) {
               File oldImgFile=new File(saveDir+"//"+mul.getParameter("oldImg"));
               if (oldImgFile.exists()) {
                  oldImgFile.delete();
               }
            }
            // 사진 파일명 변경         
            int i=-1;
            i=oldFilename.lastIndexOf(".");
            String ext=oldFilename.substring(i);   //확장자
            String fname=oldFilename.substring(0,i);  //원래파일이름
            String now=new SimpleDateFormat("yyyyMMddHms").format(new java.util.Date());
            newFilename=fname+now+ext;   //변경될 파일명
            dto.setReview_img(newFilename);
            File oldFile=new File(saveDir+"//"+oldFilename);
            File newFile=new File(saveDir+"//"+newFilename);
            oldFile.renameTo(newFile);         
         }else {
            dto.setReview_img(mul.getParameter("oldImg"));
         }
      }catch(Exception e) {
         e.printStackTrace();
      }
      return dto;
   }
}
