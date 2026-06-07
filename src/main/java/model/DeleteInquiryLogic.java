package model;

import dao.InquiriesDAO;

public class DeleteInquiryLogic {
	public static boolean execute(int id, int userid) {
		InquiriesDAO dao = new InquiriesDAO();
		boolean result = dao.deleteInquiry(id,userid);
		return result;
	}
}
