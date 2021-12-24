package forum.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteUpdateRUD;
import forum.dao.AnswerDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class AnswerServlet
 */
@WebServlet("/AnswerServlet")
public class AnswerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AnswerServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MyBean bean = new MyBean();
		bean.setQuestionTitle(request.getParameter("carry"));
		bean.setAnswer(request.getParameter("answer"));
		bean.setUserName(request.getParameter("yu"));
		bean.setUserEmail(request.getParameter("yuemail"));
		if(bean.getAnswer().trim().equals("")) {
			request.setAttribute("error", "Field is required");
			request.setAttribute("bean", bean);
			request.getRequestDispatcher("answer.jsp").forward(request, response);
		} else if(bean.getUserName().equals("")) {
			request.setAttribute("error", "Please post your comment after login");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		} else {
			if (bean.getAnswer().contains("<") || bean.getAnswer().contains(">") || bean.getAnswer().contains("S") || bean.getAnswer().contains("\"")) {
				String a = bean.getAnswer().replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll("S", "&#83").replaceAll("\"", "&#34;");																	
				ExecuteUpdateRUD query = new ExecuteUpdateRUD();
				UserDao user = new UserDao();
				user.setUserName(bean.getUserName());
				user.setUserEmail(bean.getUserEmail());
				QuestionDao question = new QuestionDao();
				question.setQuestionTitle(bean.getQuestionTitle());
				AnswerDao answer = new AnswerDao();
				answer.setAnswer(a);
				boolean status = query.insertAData(question, answer, user);
				
				if(status) {
					request.setAttribute("msg", "Your comment is added");
					request.getRequestDispatcher("home.jsp").forward(request, response);
				} else {
					request.setAttribute("error", "Something went wrong");
					request.getRequestDispatcher("answer.jsp").forward(request, response);
				}
			} else {
				ExecuteUpdateRUD query = new ExecuteUpdateRUD();
				UserDao user = new UserDao();
				user.setUserName(bean.getUserName());
				user.setUserEmail(bean.getUserEmail());
				QuestionDao question = new QuestionDao();
				question.setQuestionTitle(bean.getQuestionTitle());
				AnswerDao answer = new AnswerDao();
				answer.setAnswer(bean.getAnswer());
				boolean status = query.insertAData(question, answer, user);
				
				if(status) {
					request.setAttribute("msg", "Your comment is added");
					request.getRequestDispatcher("home.jsp").forward(request, response);
				} else {
					request.setAttribute("error", "Something went wrong");
					request.getRequestDispatcher("answer.jsp").forward(request, response);
				}
			}
		}
	}

}
