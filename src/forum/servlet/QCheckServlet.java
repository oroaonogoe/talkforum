package forum.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.dao.QuestionDao;

/**
 * Servlet implementation class QUpdateServlet
 */
@WebServlet("/QCheck")
public class QCheckServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QCheckServlet() {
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
		/*
		 * ExecuteQueryS query = new ExecuteQueryS(); List<MyBean> list =
		 * query.selectUser(null); request.setAttribute("list", list);
		 */
		String a = request.getParameter("yubean");
		String b = request.getParameter("yuuser");
		String c = request.getParameter("carry");
		MyBean bean = new MyBean();
		bean.setUserName(a);
		bean.setQuestionTitle(c);
		QuestionDao question = new QuestionDao();
		question.setUserName(b);
		question.setQuestionTitle(bean.getQuestionTitle());
		if (bean.getUserName().equals(question.getUserName()) && bean.getQuestionTitle().equals(question.getQuestionTitle())) {
			request.getRequestDispatcher("qedit.jsp").forward(request, response);
			request.setAttribute("msg", "Edit Successful");
		} else {
			request.setAttribute("error", "Can't edit other user question");
			request.getRequestDispatcher("home.jsp").forward(request, response);
		}
	}

}
