package forum.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteQueryS;
import forum.dao.AnswerDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class ViewServlet
 */
@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doAction(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doAction(request, response);
	}
	
	protected void doAction(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String un = request.getParameter("carry");
		String un1 = request.getParameter("yu");
		MyBean bean = new MyBean();
		bean.setQuestionTitle(un);
		bean.setUserName(un1);
		ExecuteQueryS query = new ExecuteQueryS();
		QuestionDao question = new QuestionDao();
		question.setQuestionTitle(bean.getQuestionTitle());
		AnswerDao answer = new AnswerDao();
		UserDao user = new UserDao();
		user.setUserName(bean.getUserName());
		List<MyBean> list = query.selectA(question,answer,user);
		request.setAttribute("list", list);
		RequestDispatcher dispatcher = request.getRequestDispatcher("view.jsp");
		dispatcher.forward(request, response);
	}

}
