package forum.bean;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class MyBean {
	private String id;
	private String userName;
	private String userEmail;
	private String userPassword;
	private String userConpass;
	private String date = getCurrentTimeStamp();
	private static final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
	//Method for time
		private static String getCurrentTimeStamp() {
			java.util.Date today = new java.util.Date();
			return dateFormat.format(today.getTime());
		}
		
		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public String getUserEmail() {
			return userEmail;
		}
		public void setUserEmail(String userEmail) {
			this.userEmail = userEmail;
		}
		public String getUserPassword() {
			return userPassword;
		}
		public void setUserPassword(String userPassword) {
			this.userPassword = userPassword;
		}
		public String getUserConpass() {
			return userConpass;
		}
		public void setUserConpass(String userConpass) {
			this.userConpass = userConpass;
		}
		public String getDate() {
			return date;
		}
		public void setDate(String date) {
			this.date = date;
		}
		
		
		// profile
		private String age;
		private String gender;
		
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public String getAge() {
			return age;
		}
		public void setAge(String age) {
			this.age = age;
		}


		// question
		private String questionTitle;
		private String questionAsk;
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
		
		//category
		private String category;
		public String getCategory() {
			return category;
		}
		public void setCategory(String category) {
			this.category = category;
		}
		
		
		//answer
		private String answer;
		public String getAnswer() {
			return answer;
		}
		public void setAnswer(String answer) {
			this.answer = answer;
		}	
		
		
		
		
}
