package forum.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteUpdateRUD;
import forum.dao.ProfileDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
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
		bean.setUserEmail(request.getParameter("email"));
		bean.setUserName(request.getParameter("name"));
		bean.setUserPassword(request.getParameter("password"));
		bean.setUserConpass(request.getParameter("confirm"));
		bean.setAge(request.getParameter("age"));
		bean.setGender(request.getParameter("gender"));
		
		if(bean.getUserEmail().trim().equals("") || bean.getUserName().trim().equals("") || bean.getUserPassword().trim().equals("") || bean.getUserConpass().trim().equals("")) {
			request.setAttribute("error", "These fields are required");
			if (bean.getUserEmail().trim().equals("") && !bean.getUserName().trim().equals("") && !bean.getUserPassword().trim().equals("") && !bean.getUserConpass().trim().equals("")) {
				request.setAttribute("error", "Email cannot be empty");
			}
			if (!bean.getUserEmail().trim().equals("") && bean.getUserName().trim().equals("") && !bean.getUserPassword().trim().equals("") && !bean.getUserConpass().trim().equals("")) {
				request.setAttribute("error", "User name cannot be empty");
			}
			if (!bean.getUserEmail().trim().equals("") && !bean.getUserName().trim().equals("") && bean.getUserPassword().trim().equals("") && !bean.getUserConpass().trim().equals("")) {
				request.setAttribute("error", "Password cannot be empty");
			}
			if (!bean.getUserEmail().trim().equals("") && !bean.getUserName().trim().equals("") && !bean.getUserPassword().trim().equals("") && bean.getUserConpass().trim().equals("")) {
				request.setAttribute("error", "Confirm password cannot be empty");
			}
			request.setAttribute("bean", bean);
			request.getRequestDispatcher("register.jsp").forward(request, response);
		} else if(!bean.getUserPassword().equals(bean.getUserConpass())) {
			request.setAttribute("error", "Password and Confirm password must be same");
			request.setAttribute("bean", bean);
			request.getRequestDispatcher("register.jsp").forward(request, response);
		} else {
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			UserDao user = new UserDao();
			user.setUserEmail(bean.getUserEmail());
			user.setUserName(bean.getUserName());
			user.setUserPassword(bean.getUserPassword());
			ProfileDao profile = new ProfileDao();
			profile.setAge(bean.getAge());
			profile.setGender(bean.getGender());
			boolean status = query.insertData(user, profile);
			if(status) {
				request.setAttribute("msg", "Register Successfull");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			} else {
				request.setAttribute("error", "User name or Email already exist.");
				request.getRequestDispatcher("register.jsp").forward(request, response);
			}
		}
	}

}
