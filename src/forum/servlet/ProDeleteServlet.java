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
import forum.dao.CategoryDao;
import forum.dao.ProfileDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class ProDeleteServlet
 */
@WebServlet("/ProDeleteServlet")
public class ProDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProDeleteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MyBean bean = new MyBean();
		bean.setUserEmail(request.getParameter("userEmail"));
		UserDao user = new UserDao();
		user.setUserEmail(bean.getUserEmail());
		ProfileDao profile = new ProfileDao();
		profile.setUserEmail(bean.getUserEmail());
		QuestionDao question = new QuestionDao();
		question.setUserEmail(bean.getUserEmail());
		CategoryDao category = new CategoryDao();
		category.setUserEmail(bean.getUserEmail());
		AnswerDao answer = new AnswerDao();
		answer.setUserEmail(bean.getUserEmail());
		
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			boolean status = query.delete(user, profile, question, category, answer);
			if (status) {
				request.setAttribute("msg", "done");
				response.sendRedirect("LoginAdminServlet");
			}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
