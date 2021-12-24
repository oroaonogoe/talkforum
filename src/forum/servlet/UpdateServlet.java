package forum.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import forum.bean.MyBean;
import forum.da.ExecuteQueryS;
import forum.da.ExecuteUpdateRUD;
import forum.dao.ProfileDao;
import forum.dao.UserDao;

/**
 * Servlet implementation class UpdateServlet
 */
@WebServlet("/Update")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MyBean bean = new MyBean();
		bean.setUserEmail(request.getParameter("email"));
		bean.setUserName(request.getParameter("name"));
		bean.setUserPassword(request.getParameter("password"));
		bean.setGender(request.getParameter("gender"));
		bean.setAge(request.getParameter("age"));
		String confirm = request.getParameter("confirm");
		
		if (bean.getUserName().trim().equals("")||bean.getUserPassword().trim().equals("")||bean.getGender().trim().equals("")||bean.getAge().trim().equals("")||confirm.trim().equals("")) {
			request.setAttribute("bean", bean);
			request.setAttribute("error", "Fields Cannot be empty");
			request.getRequestDispatcher("edit.jsp").include(request, response);
		} else if(!bean.getUserPassword().equals(confirm)) {
			request.setAttribute("error", "Your comfirming password is not match.");
			request.setAttribute("bean", bean);
			request.getRequestDispatcher("edit.jsp").forward(request, response);
		} else {
			ExecuteUpdateRUD query = new ExecuteUpdateRUD();
			UserDao user = new UserDao();
			user.setUserEmail(bean.getUserEmail());
			user.setUserName(bean.getUserName());
			user.setUserPassword(bean.getUserPassword());
			ProfileDao profile = new ProfileDao();
			profile.setGender(bean.getGender());
			profile.setAge(bean.getAge());
			boolean status = query.updateData(user, profile);
			if (status) {
				ExecuteQueryS query1 = new ExecuteQueryS();
				UserDao dao = new UserDao();
				dao.setUserEmail(bean.getUserEmail());
				List<MyBean> list = query1.selectUser(dao);
				if (!bean.getUserEmail().equals(list.get(0).getUserEmail())) {
					request.getRequestDispatcher("edit.jsp").forward(request, response);
				} else {
					request.getSession().setAttribute("sesUser", list.get(0));
					request.getRequestDispatcher("profile.jsp").forward(request, response);
				}
			} else {
				request.setAttribute("error", "Update fail, Try again");
				request.getRequestDispatcher("edit.jsp").forward(request, response);
			}
		}
	}

}
