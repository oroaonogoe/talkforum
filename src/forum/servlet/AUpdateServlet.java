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
import forum.dao.UserDao;

/**
 * Servlet implementation class AUpdateServlet
 */
@WebServlet("/AUpdate")
public class AUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AUpdateServlet() {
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
		bean.setAnswer(request.getParameter("answer"));
		bean.setUserName(request.getParameter("quser"));
		bean.setId(request.getParameter("id"));
		if (bean.getAnswer().trim().equals("")) {
			request.setAttribute("error", "can't empty");
			request.getRequestDispatcher("aedit.jsp").forward(request, response);
		} else {
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			AnswerDao answer = new AnswerDao();
			answer.setAnswer(bean.getAnswer());
			answer.setId(bean.getId());
			UserDao user = new UserDao();
			user.setUserName(bean.getUserName());
			boolean status = query.updateA(user, answer);
			if (status) {
				response.sendRedirect("ShowAllPostServlet");
			} else {
				request.setAttribute("error", "can't empty");
				request.getRequestDispatcher("aedit.jsp").forward(request, response);
			}
			
		}
	}

}
