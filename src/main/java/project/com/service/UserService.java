package project.com.service;

import java.util.List;

import javax.servlet.http.HttpSession;

import project.com.dao.UserDao;
import project.com.dto.ProjectProductDto;
import project.com.dto.ProjectUserDto;

public class UserService {
	private UserDao dao = new UserDao();
	

	public void deleteUpdate(int user_code) {
		dao.deleteUpdate(user_code);
	}
	
	public List<ProjectProductDto> getWishedProductsByUser(int user_code) {
	    return dao.getWishedProductsByUser(user_code);
	}
	
	public int insertUser(ProjectUserDto dto) {
		return dao.insert(dto);
	}
	public List<ProjectProductDto> getSellingProductsByUser(int user_code) {
	       return dao.getSellingProductsByUser(user_code);
	}
	
	public boolean login(String user_id, String pw, HttpSession session) {
       ProjectUserDto dto = dao.select(user_id);
       if (dto != null && dto.getUser_pw() != null && dto.getUser_pw().equals(pw)) {
           session.setAttribute("loginUser", dto);  // 세션 키를 loginUser로 통일
           return true;
       }
       return false;
    }
	public void delete(int user_code) {
		dao.delete(user_code);	
	}
	public void update(ProjectUserDto dto) {
		dao.update(dto);
	}
	
	
	public int nickname(String user_name2) {
		return dao.nicknameck(user_name2);
	}
	
	public int id(String user_id) {
		return dao.idck(user_id);
	}
	
}
