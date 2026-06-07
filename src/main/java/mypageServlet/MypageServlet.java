package mypageServlet;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.MypageLogic;
import model.UserInfo;

/**
 * Servlet implementation class MypageServlet
 */
@WebServlet("/MypageServlet")
public class MypageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MypageServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		//ログインせずに直接URLから来られないようにする
		if(session.getAttribute("userid") == null) {
			response.sendRedirect("LoginServlet");
			return;
		}
		int userid = (int)session.getAttribute("userid");
		
		String judgeSortStr = request.getParameter("judgeSort");
		int judgeSort = 1;
		if(judgeSortStr != null) {
			judgeSort = Integer.parseInt(judgeSortStr);
		}
		ArrayList<UserInfo> userinfo = new ArrayList<>();
		userinfo = MypageLogic.getMypage(userid,judgeSort);
		
		request.setAttribute("userinfo", userinfo);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/mypage.jsp");
		dispatcher.forward(request, response);
	}

}
