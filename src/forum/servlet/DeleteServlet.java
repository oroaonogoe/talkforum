package forum.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
//import forum.da.ExecuteUpdateRUD;
import forum.dao.AnswerDao;
import forum.dao.CategoryDao;
import forum.dao.ProfileDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class DeleteServlet
 */
@WebServlet("/Delete")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteServlet() {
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
		String a = request.getParameter("a");
		String b = request.getParameter("b");
		String c = request.getParameter("demail");
		String d = request.getParameter("dpass");
		MyBean bean = new MyBean();
		bean.setUserEmail(a);
		bean.setUserPassword(b);
		UserDao user = new UserDao();
		user.setUserEmail(a);
		user.setUserPassword(b);
		ProfileDao profile = new ProfileDao();
		profile.setUserEmail(a);
		QuestionDao question = new QuestionDao();
		question.setUserEmail(a);
		CategoryDao category = new CategoryDao();
		category.setUserEmail(a);
		AnswerDao answer = new AnswerDao();
		answer.setUserEmail(a);
		if (bean.getUserEmail().equals(c) && bean.getUserPassword().equals(d)) {
			if (bean.getUserEmail().trim().equals("") && bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			if (bean.getUserEmail().trim().equals("") && !bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			if (!bean.getUserEmail().trim().equals("") && bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			request.setAttribute("confirm", "Are you sure want to delete? Your account and data will be deleted permently.");
			request.getRequestDispatcher("confirmdelete.jsp").forward(request, response);
			/*
			 * ExecuteUpdateRUD query = new ExecuteUpdateRUD(); boolean status =
			 * query.delete(user, profile, question, category, answer); if (status) {
			 * request.getRequestDispatcher("login.jsp").forward(request, response); } else
			 * { request.setAttribute("error", "Fields cannot be empty");
			 * request.getRequestDispatcher("home.jsp").forward(request, response); }
			 */
		} else if(c.trim().equals("") || d.trim().equals("")) {
			request.setAttribute("error", "These fields are required");
			if (!c.trim().equals("") && d.trim().equals("")) {
				request.setAttribute("error", "Password cannot be empty!");
			}
			if (c.trim().equals("") && !d.trim().equals("")) {
				request.setAttribute("error", "Email cannot be empty!");
			}
			request.getRequestDispatcher("delete.jsp").forward(request, response);
		} else {
			if (bean.getUserEmail().trim().equals("") && bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			if (bean.getUserEmail().trim().equals("") && !bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			if (!bean.getUserEmail().trim().equals("") && bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Please delete your account after login");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			request.setAttribute("error", "Email or Password is incorrect. Please try Again if you want to delete.");
			request.getRequestDispatcher("delete.jsp").forward(request, response);
		}
		
	}

}
