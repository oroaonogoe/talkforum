package forum.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.dao.AnswerDao;

/**
 * Servlet implementation class ACheckServlet
 */
@WebServlet("/ACheck")
public class ACheckServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ACheckServlet() {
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
		String a = request.getParameter("yubean");
		String b = request.getParameter("yuuser");
		String c = request.getParameter("id");
		MyBean bean = new MyBean();
		bean.setUserName(a);
		bean.setId(c);
		AnswerDao answer = new AnswerDao();
		answer.setUserName(b);
		answer.setId(bean.getId());
		if (bean.getUserName().equals(answer.getUserName()) && bean.getId().equals(answer.getId())) {
			request.getRequestDispatcher("aedit.jsp").forward(request, response);
		} else {
			request.setAttribute("error", "Can't edit other user Comment");
			request.getRequestDispatcher("home.jsp").forward(request, response);
		}
	}

}
