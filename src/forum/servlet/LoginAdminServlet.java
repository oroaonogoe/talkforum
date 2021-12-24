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
import forum.dao.UserDao;

/**
 * Servlet implementation class AdminServlet
 */
@WebServlet("/LoginAdminServlet")
public class LoginAdminServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginAdminServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ExecuteQueryS query = new ExecuteQueryS();
		List<MyBean> list=query.selectUser(null);
		request.setAttribute("list", list);
		request.getRequestDispatcher("adminprofile.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MyBean bean = new MyBean();
		bean.setUserEmail(request.getParameter("email"));
		bean.setUserPassword(request.getParameter("password"));
		ExecuteQueryS query = new ExecuteQueryS();
		UserDao dao = new UserDao();
		dao.setUserEmail(bean.getUserEmail());
		List<MyBean> list = query.selectUser(null);
		
		if(bean.getUserEmail().trim().equals("") || bean.getUserPassword().trim().equals("")) {
			request.setAttribute("error", "Fields cannot be Empty");
			request.getRequestDispatcher("adminlogin.jsp").forward(request, response);
		
		} else if (!bean.getUserEmail().equals(list.get(0).getUserEmail()) || !bean.getUserPassword().equals(list.get(0).getUserPassword())) {
			if(!bean.getUserEmail().equals(list.get(0).getUserEmail()) && bean.getUserPassword().equals(list.get(0).getUserPassword())) {
				request.setAttribute("error", "Email is incorrect");
			}
			if(bean.getUserEmail().equals(list.get(0).getUserEmail()) && !bean.getUserPassword().equals(list.get(0).getUserPassword())) {
				request.setAttribute("error", "Password is incorrect");
			}
			if(!bean.getUserEmail().equals(list.get(0).getUserEmail()) && !bean.getUserPassword().equals(list.get(0).getUserPassword())) {
				request.setAttribute("error", "Email or Password is incorrect");
			}
			request.getRequestDispatcher("adminlogin.jsp").forward(request, response);
		} else {
			request.setAttribute("list", list);
			request.getRequestDispatcher("adminprofile.jsp").forward(request, response);
		}
	}

}
