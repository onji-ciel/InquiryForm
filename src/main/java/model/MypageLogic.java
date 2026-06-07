package model;

import java.util.ArrayList;

import dao.InquiriesUsersDAO;

public class MypageLogic {
	public static ArrayList<UserInfo> getMypage(int userid, int judgeSort){
		ArrayList<UserInfo> userinfo = new ArrayList<>();
		InquiriesUsersDAO dao = new InquiriesUsersDAO();
		userinfo = dao.getUserInfo(userid, judgeSort);
		return userinfo;
	}
}
