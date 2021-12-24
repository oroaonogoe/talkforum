package forum.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteUpdateRUD;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class QUpdateServlet
 */
@WebServlet("/QUpdate")
public class QUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QUpdateServlet() {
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
		bean.setQuestionTitle(request.getParameter("qtitle"));
		bean.setQuestionAsk(request.getParameter("qask"));
		bean.setUserName(request.getParameter("quser"));
		if (bean.getQuestionAsk().trim().equals("")) {
			request.setAttribute("error", "can't empty");
			request.getRequestDispatcher("qedit.jsp").forward(request, response);
		} else {
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			QuestionDao question = new QuestionDao();
			question.setQuestionTitle(bean.getQuestionTitle());
			question.setQuestionAsk(bean.getQuestionAsk());
			UserDao user = new UserDao();
			user.setUserName(bean.getUserName());
			boolean status = query.updateQ(user, question);
			if (status) {
				request.setAttribute("msg", "Successfully edited");
				response.sendRedirect("ShowAllPostServlet");
			} else {
				request.setAttribute("error", "can't empty");
				request.getRequestDispatcher("qedit.jsp").forward(request, response);
			}
			
		}
	}

}
