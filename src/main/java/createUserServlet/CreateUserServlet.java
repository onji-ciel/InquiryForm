package createUserServlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.tomcat.jakartaee.commons.lang3.StringUtils;

import model.ChooseErrorMsg;
import model.User;
import model.Users;

/**
 * Servlet implementation class CreateUser
 */
@WebServlet("/CreateUserServlet")
public class CreateUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CreateUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/createUser.jsp");
		dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		username = StringUtils.defaultString(username);
		email = StringUtils.defaultString(email);
		
		//username,email,passwordが条件を満たしてないならエラーにあったエラーメッセージを出力
		String errorMsg = ChooseErrorMsg.chooseErrorMsg(username,email,password);
		if(!errorMsg.equals("")) {
			request.setAttribute("errorMsg", errorMsg);
			request.setAttribute("username", username);
			request.setAttribute("mail", email);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/createUser.jsp");
			dispatcher.forward(request, response);
			return;
		}
		
		User user = new User(username,email,password);
		Users users = new model.CreateUserLogic().addUsers(user);     //変更5/28
		
		//メールアドレスが既に使用されてるかの判定
		if(users == null) {
			request.setAttribute("errorMsg", "メールアドレスは既に使用されています。");
			request.setAttribute("username", username);
			request.setAttribute("mail", email);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/createUser.jsp");
			dispatcher.forward(request, response);
			return;
		}
		
		HttpSession session = request.getSession();
		session.setAttribute("userid", users.getId());
		session.setAttribute("name",users.getUsername());
		session.setAttribute("mail", users.getEmail());
		response.sendRedirect("InquiryServlet");
	}

}
