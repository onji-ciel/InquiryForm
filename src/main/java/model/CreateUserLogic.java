package model;

import dao.UsersDAO;

public class CreateUserLogic {
	public Users addUsers(User user) {
		UsersDAO dao = new UsersDAO();
		int countemail = dao.countEmail(user.getEmail());
		if(countemail != 0) {
			return null;
		}
		
		Users users = dao.addUser(user);                                       //修正5/28
		return users;
	}
}
