package model;

import dao.UsersDAO;

public class LoginLogic {
	public Users login(Login login) {
		UsersDAO dao = new UsersDAO();
		Users users = dao.findByLogin(login);
		return users;
	}
}
