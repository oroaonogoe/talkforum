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
import forum.dao.QuestionDao;

/**
 * Servlet implementation class SearchServlet
 */
@WebServlet("/Search")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchServlet() {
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
		String a = request.getParameter("qtitle");
		MyBean bean = new MyBean();
		bean.setQuestionTitle(a);
		QuestionDao question = new QuestionDao();
		question.setQuestionTitle(bean.getQuestionTitle());
		ExecuteQueryS query = new ExecuteQueryS();
		List<MyBean> list = query.selectQ(question);
		if (list.size()==0) {
			if(bean.getQuestionTitle().trim().equals("")) {
				request.setAttribute("error", "Fields cannot be Empty");
				request.getRequestDispatcher("showallpost.jsp").forward(request, response);
			}
			request.setAttribute("error", "Title not found!");
			request.getRequestDispatcher("question.jsp").forward(request, response);
		} else {
			request.getSession().setAttribute("QSearch", list.get(0));
			request.getRequestDispatcher("showsearch.jsp").forward(request, response);
		}
	}

}
