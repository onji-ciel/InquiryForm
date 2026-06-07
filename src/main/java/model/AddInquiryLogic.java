package model;

import dao.InquiriesDAO;

public class AddInquiryLogic {
	public static boolean execute(Inquiry INQUIRY) {
		InquiriesDAO dao = new InquiriesDAO();
		boolean result = dao.addInquiry(INQUIRY.getId(),INQUIRY.getInquiry());
		return result;
	}
}
