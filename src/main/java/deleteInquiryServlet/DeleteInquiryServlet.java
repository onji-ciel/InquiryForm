package deleteInquiryServlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.DeleteInquiryLogic;

/**
 * Servlet implementation class DeleteInquiryServlet
 */
@WebServlet("/DeleteInquiryServlet")
public class DeleteInquiryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteInquiryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String idStr = request.getParameter("id");
		int id = Integer.parseInt(idStr);
		
		HttpSession session = request.getSession();
		int userid = (int)session.getAttribute("userid");
		
		boolean result = DeleteInquiryLogic.execute(id, userid);
		
		if(result) {
			response.sendRedirect("MypageServlet");
		}else {
			request.setAttribute("deleteErrorMsg", "お問い合わせの削除が失敗しました。");
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/Mypage.jsp");
			dispatcher.forward(request, response);
		}
	}

}
