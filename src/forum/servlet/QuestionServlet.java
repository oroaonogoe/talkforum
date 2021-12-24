package forum.servlet;

import java.io.IOException;
/*import java.io.PrintWriter;*/

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteUpdateRUD;
import forum.dao.CategoryDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class QuestionServlet
 */
@WebServlet("/QuestionServlet")
public class QuestionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuestionServlet() {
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
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		//PrintWriter out = response.getWriter();
		MyBean bean = new MyBean();
		bean.setUserName(request.getParameter("yu"));
		bean.setQuestionTitle(request.getParameter("questionTitle"));
		bean.setQuestionAsk(request.getParameter("questionAsk"));
		bean.setCategory(request.getParameter("category"));
		bean.setUserEmail(request.getParameter("yuemail"));
		
		
		if (bean.getQuestionTitle().trim().equals("") || bean.getQuestionAsk().trim().equals("") || bean.getCategory().trim().equals("")) {
			request.setAttribute("error", "These fields are required");
			if (bean.getQuestionTitle().trim().equals("") && !bean.getQuestionAsk().trim().equals("")) {
				request.setAttribute("error", "Question title is empty");
			}
			if (!bean.getQuestionTitle().trim().equals("") && bean.getQuestionAsk().trim().equals("")) {
				request.setAttribute("error", "Subject is empty");
			}
			request.setAttribute("bean", bean);
			request.getRequestDispatcher("question.jsp").forward(request, response);
		} else if(bean.getUserName().equals("")) {
			request.setAttribute("error", "Please ask your question after login");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		} else {
			if (bean.getQuestionAsk().contains("<") || bean.getQuestionAsk().contains(">") || bean.getQuestionAsk().contains("S") || bean.getQuestionAsk().contains("\"")) {
				String a = bean.getQuestionAsk().replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll("S", "&#83").replaceAll("\"", "&#34;");
			
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			UserDao user = new UserDao();
			user.setUserName(bean.getUserName());
			user.setUserEmail(bean.getUserEmail());
			QuestionDao question = new QuestionDao();
			question.setQuestionTitle(bean.getQuestionTitle());
			question.setQuestionAsk(a);
			CategoryDao category = new CategoryDao();
			category.setCategory(bean.getCategory());
			boolean status = query.insertQData(question, category, user);
				if (status) {
					request.setAttribute("msg", "Successful");
					request.getRequestDispatcher("home.jsp").forward(request, response);				
				} else {
					request.setAttribute("error", "Fail");
					request.getRequestDispatcher("question.jsp").forward(request, response);
				}
			} else {
				ExecuteUpdateRUD query = new ExecuteUpdateRUD();
				UserDao user = new UserDao();
				user.setUserName(bean.getUserName());
				user.setUserEmail(bean.getUserEmail());
				QuestionDao question = new QuestionDao();
				question.setQuestionTitle(bean.getQuestionTitle());
				question.setQuestionAsk(bean.getQuestionAsk());
				CategoryDao category = new CategoryDao();
				category.setCategory(bean.getCategory());
				boolean status = query.insertQData(question, category, user);
					if (status) {
						request.setAttribute("msg", "You Asked a Question");
						request.getRequestDispatcher("home.jsp").forward(request, response);				
					} else {
						request.setAttribute("error", "Fail");
						request.getRequestDispatcher("question.jsp").forward(request, response);
					}
			}
		}
	}

}
