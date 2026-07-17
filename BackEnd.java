/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;
import java.util.Scanner;
/**
 * BackEnd
 * class takes care of running most of the logic in the program
 */
public class BackEnd {
    private User currUser;
    private Database db = new Database();
    private String adminPass = "admin";
    
    public BackEnd(){
        
    }
    
    //HELPER METHODS
    
    /* quizEditQuestion
    helper method used to set question variables according to input*/ 
    
    private void quizEditQuestion( Quiz quiz, int qNum, String qProblem, String[] qAns, int qAnsKey, int points){
        if(qNum <= 0){
            return;
        }
        Question question = quiz.getQuestion(qNum);
        if(qProblem != null){
            question.setProblem(qProblem);
        }
        if(qAns != null){
            question.setAnswers(qAns);
        }
        if(qAnsKey > 0){
            question.setAnswerKey(qAnsKey);
        }
        if(points > 0){
            question.setPoints(points);
        }
    }
    
    //METHODS
    
    /* Login
    overloaded mehtod used to check if username and password match a particular user*/
    
    public boolean logIn(String username, String password){
        User user = db.getUser(username);
        if(user == null){
            return false;
        }else if(user.getPassword().equals(password)){
            currUser = user;
            return true;
        }else{
            return false;
        }
    }
    
    /* Login
    overloaded mehtod used to check if userId and password match a particular user*/
    public boolean logIn(int userId, String password){
        User user = db.getUser(userId);
        if(user == null){
            return false;
        }else if(user.getPassword().equals(password)){
            currUser = user;
            return true;
        }else{
            return false;
        }
    }
    
    /* Logout
    method used to remove the current user from system*/
    public void LogOut(){
        this.currUser = null;
    }
    
    /* register 
    overloaded method to create a public user user*/
    public boolean register(String username, String password){
        if(db.getUser(username) == null){
            db.addUser(username, password);
            return true;
        }else{
            return false;
        }
    }
    
    /* register 
    overloaded method to create an admin user who knows the admin password*/
    public boolean register(String username, String password, String adminPass){
        if(db.getUser(username) == null && adminPass.equals(this.adminPass)){
            db.addUser(username, password, adminPass);
            return true;
        }else{
            return false;
        }
    }
    /* getCurrUser
    gets the current user*/
    public User getCurrUser(){
        return this.currUser;
    }
    /* getQuizList 
    gets the list of quizes available*/
    public Quiz[] getQuizList(){
        return db.getQuizList();
    }
    
    /* playQuiz
    plays the quiz and didsplays all the questions in the current quiz */
    
    public void playQuiz(int quizId){
        Scanner sc = new Scanner(System.in);
        Quiz quiz = db.getQuiz(quizId);
        int quizLength = quiz.getQuizLength();
        int totalScore = 0;
        for(int i = 1; i <= quizLength; i++){
            Question question = quiz.getQuestion(i);
            System.out.println("Q" + i + ". " + question.getProblem());
            System.out.println(question.getPoints() + " points");
            System.out.println("");
            for(int j = 0; j < question.getAnswers().length; j++){
                System.out.println((j+ 1) + ". " + question.getAnswers()[j]);
            }
            System.out.print("input: ");
            int userInput = sc.nextInt();
            sc.nextLine();
            boolean isCorrect = question.checkAnswer(userInput - 1);
            if(isCorrect){
                System.out.println("Correct!");
                totalScore = question.getPoints();
            }else{
                System.out.println("Wrong! correct answer is " + question.getAnswerKey() + 1);
            }
            System.out.println("-----------------------------------------------");
        }
        
        System.out.println("You scored " + totalScore + "/" + quiz.getMaxScore() +" this quiz!");
    }
    
    /* addQuiz
    adds a new quiz into the quiz list*/
    public void addQuiz(int quizLength){
        db.addQuiz(quizLength);
    }
    
    /* editQuiz
    method takes variables that make a quiz AND question object in order to alter either the quiz or questions*/
    public boolean editQuiz(int quizId, int qNum, int qLength, String qProblem, String[] qAns, int qAnsKey, int points){
        Quiz quiz = db.getQuiz(quizId);
        if(quiz == null){
            return false;
        }else if(qNum > quiz.getQuizLength() || qNum < 0){
            return false;
        }else if(qLength <= 0){
            quizEditQuestion(quiz, qNum, qProblem, qAns, qAnsKey, points);
            return true;
        }else if(qLength > 0){
            quiz.setQuizLength(qLength);
            quizEditQuestion(quiz, qNum, qProblem, qAns, qAnsKey, points);
            return true;
        }else{
            return false;
        }
    }
    
    /* getFeedbackList
    gets the list of feedback in database*/
    public Feedback[] getFeedbackList(){
        return db.getFeedbackList();
    }
    /* sendFeedback
    allows users to send feedback to system*/
    public int sendFeedback(int rating, String feedback){
        return db.addFeedback(rating, feedback, this.currUser);
    }
    /* deleteFeedback 
    allows admins to delete feedback from any user*/
    public void deleteFeedback(int feedbackId){
        db.deleteFeedback(feedbackId);
    }
    /* getRecList
    retrieves recommendation list of evereything*/
    public Recommendation[] getRecList(){
        return db.getRecList();
    }
    /* addRecommendation
    allows admin users to add new recommendations*/
    public int addRecommendation(String name, String body){
        return db.addRec(name, body);
    }
    /* deleteRecommendation
    allows admin users to remove one recommendation from list*/
    public void deleteRecommendation(int recId){
        db.deleteRec(recId);
    }
    /* editRecommendation
    allows admin user to change contents of a recommendation*/
    public void editRecommendation(int recIndex, String name, String body){
        if(name != null){
            db.getRecList()[recIndex - 1].setName(name);
        }
        if(body != null){
            db.getRecList()[recIndex - 1].setBody(body);
        }
    }
    
}
