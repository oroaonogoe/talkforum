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
 * Servlet implementation class UserUpdateServlet
 */
@WebServlet("/UserUpdateServlet")
public class UserUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserUpdateServlet() {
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
		bean.setUserPassword(request.getParameter("password"));
		ExecuteQueryS query = new ExecuteQueryS();
		UserDao dao = new UserDao();
		dao.setUserEmail(bean.getUserEmail());
		List<MyBean> list = query.selectUser(dao);
		if (list.size()==0) {
			if(bean.getUserEmail().trim().equals("") || bean.getUserPassword().trim().equals("")) {
				request.setAttribute("error", "Fields cannot be Empty");
				request.getRequestDispatcher("new.jsp").forward(request, response);
			}
			request.setAttribute("error", "Account does not exist. Please register first.");
			request.getRequestDispatcher("register.jsp").forward(request, response);
		} else if (!bean.getUserPassword().equals(list.get(0).getUserPassword())) {
			request.setAttribute("error", "Password is incorrect");
			request.getRequestDispatcher("new.jsp").forward(request, response);
		} else {
			request.getSession().setAttribute("sesUser", list.get(0));
			request.getRequestDispatcher("home.jsp").forward(request, response);
		}
	}

}
