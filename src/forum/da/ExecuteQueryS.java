package forum.da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import forum.bean.MyBean;
import forum.dao.AnswerDao;
import forum.dao.CategoryDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

public class ExecuteQueryS {
	private static Connection con=null;
	private String selectOne="select * from user u, profile p where u.User_email=p.Profile_email and u.User_email=?";
	private String selectAll="select * from user u, profile p where u.User_email=p.Profile_email";
	private String selectqOne="select * from question q, category c where q.Question_title=c.Category_title and q.Question_title=?";
	private String selectqAll="select * from question q, category c where q.Question_title=c.Category_title";
	private String selectaOne="select * from answer a, question q where q.Question_title=a.Question_title and q.Question_title=?";
	//private String selectaAll="select * from answer a, question q where q.Question_title=a.Question_title";
	private String selectC="select * from question q, category c where q.Question_title=c.Category_title and c.Category=?";
	
	static {
		con=ConnectionProvider.getConnection();
	}
	public List<MyBean> selectUser(UserDao dao){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
		try {
			if(dao!=null) {
				ps=con.prepareStatement(selectOne);
				ps.setString(1, dao.getUserEmail());
			}else {
				ps=con.prepareStatement(selectAll);
			}
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				MyBean bean=new MyBean();
				bean.setUserEmail(rs.getString("u.User_email"));
				bean.setUserPassword(rs.getString("u.User_password"));
				bean.setUserName(rs.getString("u.User_name"));
				bean.setAge(rs.getString("p.Age"));
				bean.setGender(rs.getString("p.Gender"));
				bean.setDate(rs.getString("u.User_registerdate"));
				list.add(bean);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	public List<MyBean> selectQ(QuestionDao dao){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
		try {
			if(dao!=null) {
				ps=con.prepareStatement(selectqOne);
				ps.setString(1, dao.getQuestionTitle());
			}else {
				ps=con.prepareStatement(selectqAll);
			}
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				MyBean bean=new MyBean();
				bean.setQuestionTitle(rs.getString("q.Question_title"));
				bean.setQuestionAsk(rs.getString("q.Question_ask"));
				bean.setCategory(rs.getString("c.Category"));
				bean.setDate(rs.getString("q.Question_date"));
				bean.setUserName(rs.getString("q.User_name"));
				list.add(bean);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	public List<MyBean> selectA(QuestionDao question, AnswerDao answer, UserDao user){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectaOne);
				ps.setString(1, question.getQuestionTitle());
				
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();
					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setAnswer(rs.getString("a.Answer"));
					bean.setDate(rs.getString("a.Answer_date"));
					bean.setUserName(rs.getString("a.User_name"));
					bean.setId(rs.getString("a.id"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectJava(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "java");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectPython(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "python");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectJavaScript(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "javascript");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectSwift(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "swift");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectObjectC(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "object c");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectCSharp(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "c#");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectC(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "c");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectCDoublePlus(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "c++");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectRuby(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "ruby");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectPHP(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "php");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectKotlin(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "kotlin");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectGo(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "go");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectTypeScript(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "typescript");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectRust(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "rust");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectSQL(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "sql");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
	public List<MyBean> selectOther(CategoryDao category,QuestionDao question){
		List<MyBean> list= new ArrayList<MyBean>();
		PreparedStatement ps = null;
			try {
				ps=con.prepareStatement(selectC);
				ps.setString(1, "other");
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					MyBean bean=new MyBean();

					bean.setQuestionTitle(rs.getString("q.Question_title"));
					bean.setQuestionAsk(rs.getString("q.Question_ask"));
					bean.setCategory(rs.getString("c.Category"));
					bean.setDate(rs.getString("q.Question_date"));
					bean.setUserName(rs.getString("q.User_name"));
					list.add(bean);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return list;
	}
}
