package forum.dao;

public class QuestionDao {
	private String userEmail;
	private String questionTitle;
	private String questionAsk;
	private String userName;
	
	
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getQuestionTitle() {
		return questionTitle;
	}
	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}
	public String getQuestionAsk() {
		return questionAsk;
	}
	public void setQuestionAsk(String questionAsk) {
		this.questionAsk = questionAsk;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
}
