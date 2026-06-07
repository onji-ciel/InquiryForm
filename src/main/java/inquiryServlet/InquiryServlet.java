package inquiryServlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.tomcat.jakartaee.commons.lang3.StringUtils;

/**
 * Servlet implementation class InquirySetvlet
 */
@WebServlet("/InquiryServlet")
public class InquiryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InquiryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String name = (String)session.getAttribute("name");
		String mail = (String)session.getAttribute("mail");
		String inquiry = (String)session.getAttribute("inquiry");
		name = StringUtils.defaultString(name);
		mail = StringUtils.defaultString(mail);
		inquiry = StringUtils.defaultString(inquiry);

		request.setAttribute("name1", name);
		request.setAttribute("mail1", mail);
		request.setAttribute("inquiry1", inquiry);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/inquiry.jsp");
		dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String name = request.getParameter("name");
		String mail = request.getParameter("mail");
		String inquiry = request.getParameter("inquiry");
		
		if(true) {
			HttpSession session = request.getSession();
			session.setAttribute("name", name);
			session.setAttribute("mail", mail);
			session.setAttribute("inquiry", inquiry);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/confirmInquiry.jsp");
			dispatcher.forward(request, response);
		}
	}

}
