package addIncuiryServlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.AddInquiryLogic;
import model.Inquiry;

/**
 * Servlet implementation class CompleteInquiry
 */
@WebServlet("/AddInquiryServlet")
public class AddInquiryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddInquiryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    //inquiryテーブルへの登録
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		int id = (int)session.getAttribute("userid");
		String name = (String)session.getAttribute("name");
		String mail = (String)session.getAttribute("mail");
		String inquiry = (String)session.getAttribute("inquiry");
		
		Inquiry INQUIRY = new Inquiry(name,mail,inquiry,id);
		boolean result = AddInquiryLogic.execute(INQUIRY);
		
		if(result) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/completeInquiry.jsp");
			dispatcher.forward(request, response);
		}else {
			request.setAttribute("DBerrorMsg", "データベースへの登録が失敗しました。");
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/confirmInquiry.jsp");
			dispatcher.forward(request, response);
		}
		
		session.invalidate();
	}

}
