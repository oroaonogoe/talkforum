package forum.da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import forum.bean.MyBean;
import forum.dao.AnswerDao;
import forum.dao.CategoryDao;
import forum.dao.ProfileDao;
import forum.dao.QuestionDao;
import forum.dao.UserDao;

public class ExecuteUpdateRUD {
	private static Connection con=null;
	//User
	private String insertUser="insert into user (id,User_email,User_name,User_password,User_registerdate) values(?,?,?,?,?)";
	private String insertProfile="insert into profile (id,Profile_email,Age,Gender,Profile_date) values(?,?,?,?,?)";
	private String bigid ="SELECT id FROM talkforum.user order by id DESC Limit 1";
	
	//Question
	private String insertQuestion="insert into question (id,Question_title,Question_ask,Question_date,User_name,User_email) values(?,?,?,?,?,?)";
	private String insertCategory="insert into category (id,Category_title,Category,Question_date,User_name,User_email) values(?,?,?,?,?,?)";
	private String bigid1 = "SELECT id FROM talkforum.question order by id DESC Limit 1";
	
	//Answer
	private String insertAnswer="insert into answer (id,Question_title,Answer,Answer_date,User_name,User_email) values(?,?,?,?,?,?)";
	private String bigid2 = "SELECT id FROM talkforum.answer order by id DESC Limit 1";
	
	//Update
	private String updateUser="update user set User_name=?, User_password=? where User_email=?";
	private String updateProfile="update profile set Age=?, Gender=? where Profile_email=?";
	private String updateQUser="update question set User_name=? where User_email=?";
	private String updateAUser="update answer set User_name=? where User_email=?";
	
	private String updateQask = "update question set Question_ask=? where User_name=? and Question_title=?";
	private String updateAask = "update answer set Answer=? where User_name=? and id=?";
	
	//delete
	private String delete1 = "delete from user where User_email=?";
	private String delete2 = "delete from profile where Profile_email=?";
	private String delete3 = "delete from question where User_email=?";
	private String delete4 = "delete from category where User_email=?";
	private String delete5 = "delete from answer where User_email=?";
	
	
	static {
		con=ConnectionProvider.getConnection();
	}
	//Insert Profile
	public boolean insertData(UserDao user,ProfileDao profile) {
		MyBean bean = new MyBean();
		int theid = 0;
		
		PreparedStatement ps2 = null;
		try {
			ps2=con.prepareStatement(bigid);
			
			ResultSet rs=ps2.executeQuery();
			while(rs.next()) {
				theid = rs.getInt("id");
				
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		++theid;
		
		try {
			PreparedStatement ps=con.prepareStatement(insertUser);
			ps.setInt(1, theid);
			ps.setString(2, user.getUserEmail());
			ps.setString(3, user.getUserName());
			ps.setString(4, user.getUserPassword());
			ps.setString(5, bean.getDate());
			ps.executeUpdate();
			ps=con.prepareStatement(insertProfile);
			ps.setInt(1, theid);
			ps.setString(2, user.getUserEmail());
			ps.setString(3, profile.getAge());
			ps.setString(4, profile.getGender());
			ps.setString(5, bean.getDate());
			ps.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			return false;
		}
		return true;
	}
	
	 
	
	// start question method
	public boolean insertQData(QuestionDao question,CategoryDao category,UserDao user) {
		MyBean bean = new MyBean();
		int theid = 0;
		
		PreparedStatement ps2 = null;
		try {
			ps2=con.prepareStatement(bigid1);
			
			ResultSet rs=ps2.executeQuery();
			while(rs.next()) {
				theid = rs.getInt("id");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		++theid;
		
		try {
			PreparedStatement ps=con.prepareStatement(insertQuestion);
			ps.setInt(1, theid);
			ps.setString(2, question.getQuestionTitle());
			ps.setString(3, question.getQuestionAsk());
			ps.setString(4, bean.getDate());
			ps.setString(5, user.getUserName());
			ps.setString(6, user.getUserEmail());
			ps.executeUpdate();
			/////////////////////////////////////////////////////////////////
			ps=con.prepareStatement(insertCategory);
			ps.setInt(1, theid);
			ps.setString(2, question.getQuestionTitle());
			ps.setString(3, category.getCategory());
			ps.setString(4, bean.getDate());
			ps.setString(5, user.getUserName());
			ps.setString(6, user.getUserEmail());
			ps.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			return false;
		}
		return true;
	}
	
	//insert answer method
	public boolean insertAData(QuestionDao question,AnswerDao answer, UserDao user) {
		MyBean bean = new MyBean();
		int theid = 0;
		
		PreparedStatement ps2 = null;
		try {
			ps2=con.prepareStatement(bigid2);
			
			ResultSet rs=ps2.executeQuery();
			while(rs.next()) {
				theid = rs.getInt("id");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		++theid;
		
		try {
			PreparedStatement ps=con.prepareStatement(insertAnswer);
			ps.setInt(1, theid);
			ps.setString(2, question.getQuestionTitle());
			ps.setString(3, answer.getAnswer());
			ps.setString(4, bean.getDate());
			ps.setString(5, user.getUserName());
			ps.setString(6, user.getUserEmail());
			ps.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			return false;
		}
		return true;
	}
	public boolean updateData(UserDao user, ProfileDao profile) {
		try {
			PreparedStatement ps=con.prepareStatement(updateUser);
			ps.setString(1, user.getUserName());
			ps.setString(2, user.getUserPassword());
			ps.setString(3, user.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(updateProfile);
			ps.setString(1, profile.getAge());
			ps.setString(2, profile.getGender());
			ps.setString(3, user.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(updateQUser);
			ps.setString(1, user.getUserName());
			ps.setString(2, user.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(updateAUser);
			ps.setString(1, user.getUserName());
			ps.setString(2, user.getUserEmail());
			ps.executeUpdate();
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public boolean updateQ(UserDao user, QuestionDao question) {
		try {
			PreparedStatement ps=con.prepareStatement(updateQask);
			ps.setString(1, question.getQuestionAsk());
			ps.setString(2, user.getUserName());
			ps.setString(3, question.getQuestionTitle());
			ps.executeUpdate();
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public boolean updateA(UserDao user, AnswerDao answer) {
		try {
			PreparedStatement ps=con.prepareStatement(updateAask);
			ps.setString(1, answer.getAnswer());
			ps.setString(2, user.getUserName());
			ps.setString(3, answer.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public boolean delete(UserDao user, ProfileDao profile, QuestionDao question, CategoryDao category, AnswerDao answer) {
		try {
			PreparedStatement ps=con.prepareStatement(delete1);
			ps.setString(1, user.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(delete2);
			ps.setString(1, profile.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(delete3);
			ps.setString(1, question.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(delete4);
			ps.setString(1, category.getUserEmail());
			ps.executeUpdate();
			
			ps=con.prepareStatement(delete5);
			ps.setString(1, answer.getUserEmail());
			ps.executeUpdate();
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	
}
