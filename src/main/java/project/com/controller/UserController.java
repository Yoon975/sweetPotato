package project.com.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import project.com.dto.ProjectProductDto;
import project.com.dto.ProjectUserDto;
import project.com.service.UserService;

@WebServlet("/user/*")
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    UserService service = new UserService();

    String pathInfo = "";

    public UserController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        HttpSession session = request.getSession();
        ProjectUserDto sessDto = (ProjectUserDto) session.getAttribute("loginUser");

        pathInfo = request.getPathInfo();
        String view = "";

        if (pathInfo == null || pathInfo.equals("/*")) {
            view = "/userproject/ProjectUserLogin.jsp";

        } else if (pathInfo.equals("/loginOk.do")) {
            String userid = request.getParameter("userid");
            String pw = request.getParameter("user_pw");
            if (service.login(userid, pw, session)) {
                view = "/main.jsp";
            } else {
                view = "/userproject/ProjectUserLoginErr.jsp";
            }

        } else if (pathInfo.equals("/login.do")) {
            view = "/userproject/ProjectUserLogin.jsp";

        } else if (pathInfo.equals("/insert.do")) {
            view = "/userproject/ProjectUserInsert.jsp";

        } else if (pathInfo.equals("/insertOk.do")) {
            ProjectUserDto dto = new ProjectUserDto();

            String user_name2 = request.getParameter("user_name2");
            String user_name = request.getParameter("user_name");
            String user_id = request.getParameter("user_id");
            String user_pw = request.getParameter("user_pw");
            String phone = request.getParameter("phone");
            String email_id = request.getParameter("email_id");
            String email_domain = request.getParameter("email_domain");
            String region = request.getParameter("region");
            String email = email_id + "@" + email_domain;
            dto.setUser_name2(user_name2);
            dto.setUser_name(user_name);
            dto.setUser_id(user_id);
            dto.setUser_pw(user_pw);
            dto.setPhone(phone);
            dto.setEmail(email);
            dto.setRegion(region);

            service.insertUser(dto);
            view = "/userproject/ProjectUserLogin.jsp";

        } else if (pathInfo.equals("/logout.do")) {
            session.invalidate();
            view = "/main.jsp";

        } else if (pathInfo.equals("/detail.do")) {
            ProjectUserDto loginUser = (ProjectUserDto) session.getAttribute("loginUser");
            if (loginUser != null) {
                int user_code = loginUser.getUser_code();
                List<ProjectProductDto> wishList = service.getWishedProductsByUser(user_code);
                List<ProjectProductDto> sellingList = service.getSellingProductsByUser(user_code);

                request.setAttribute("wishList", wishList);
                request.setAttribute("sellingList", sellingList);
                view = "/userproject/ProjectUserDetail.jsp";
            } else {
                view = "/userproject/ProjectUserLogin.jsp";
            }

        } else if (pathInfo.equals("/deleteOk.do")) {
            service.deleteUpdate(Integer.parseInt(request.getParameter("user_code")));
            session.invalidate();
            view = "/userproject/ProjectUserLogin.jsp";

        } else if (pathInfo.equals("/update.do")) {
            view = "/userproject/ProjectUserUpdate.jsp";

        } else if (pathInfo.equals("/updateOk.do")) {
            ProjectUserDto dto = new ProjectUserDto();
            String user_name2 = request.getParameter("user_name2");
            String user_name = request.getParameter("user_name");
            String user_id = request.getParameter("user_id");
            String user_pw = request.getParameter("user_pw");
            String phone = request.getParameter("phone");
            String email = request.getParameter("email_id") + "@" + request.getParameter("email_domain");
            String region = request.getParameter("region");
            dto.setUser_name2(user_name2);
            dto.setUser_name(user_name);
            dto.setUser_id(user_id);
            dto.setUser_pw(user_pw);
            dto.setPhone(phone);
            dto.setEmail(email);
            dto.setRegion(region);
            dto.setUser_code(sessDto.getUser_code());
            service.update(dto);
            session.setAttribute("sessionDto", dto);
            session.invalidate();
            view = "/userproject/ProjectUserLogin.jsp";

        } else if (pathInfo.equals("/nicknameCk.do")) {
            // 닉네임 중복 검사
            String nick = request.getParameter("nick");
            String id = request.getParameter("id");
            int result = service.nickname(nick);

            if (result == 0) {
                request.setAttribute("msg", "사용가능");
            } else {
                request.setAttribute("msg", "사용중");
            }
            request.setAttribute("nick", nick);
            request.setAttribute("id", id);

            // 기존 아이디 중복 검사 결과도 유지
            String idmsg = request.getParameter("idmsg");
            request.setAttribute("Idmsg", idmsg != null ? idmsg : "");

            view = "/userproject/ProjectUserInsert.jsp";

        } else if (pathInfo.equals("/IdCk.do")) {
            // 아이디 중복 검사
            String id = request.getParameter("id");
            String nick = request.getParameter("nick");
            int result = service.id(id);

            if (result == 0) {
                request.setAttribute("Idmsg", "사용가능");
            } else {
                request.setAttribute("Idmsg", "사용중");
            }
            request.setAttribute("id", id);
            request.setAttribute("nick", nick);

            // 기존 닉네임 중복 검사 결과도 유지
            String msg = request.getParameter("msg");
            request.setAttribute("msg", msg != null ? msg : "");

            view = "/userproject/ProjectUserInsert.jsp";

        } else if (pathInfo.equals("/check.do")) {
            // 아이디, 닉네임 동시에 중복검사
            String id = request.getParameter("id");
            String nick = request.getParameter("nick");
            int result = service.id(id);
            int result2 = service.nickname(nick);

            if (result == 0) {
                request.setAttribute("Idmsg", "사용가능");
            } else {
                request.setAttribute("Idmsg", "사용중");
            }

            if (result2 == 0) {
                request.setAttribute("msg", "사용가능");
            } else {
                request.setAttribute("msg", "사용중");
            }

            request.setAttribute("id", id);
            request.setAttribute("nick", nick);

            view = "/userproject/ProjectUserInsert.jsp";
        }else if (pathInfo.equals("/productLike.do")) {
        	//상품 찜 목록
            ProjectUserDto loginUser = (ProjectUserDto) session.getAttribute("loginUser");
            if (loginUser != null) {
                int user_code = loginUser.getUser_code();
                List<ProjectProductDto> wishList = service.getWishedProductsByUser(user_code);

                request.setAttribute("wishList", wishList);
                view = "/userproject/productLike.jsp";
            }
        }

        // view가 안 정해졌으면 로그인 페이지로
        if(view == null || view.isEmpty()) {
            view="/userproject/ProjectUserLogin.jsp";
        }
        request.getRequestDispatcher(view).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
