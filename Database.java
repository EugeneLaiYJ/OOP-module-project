/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * 
 */
public class Database {
    
    //VARIABLES
    
    private Quiz[] quizList;
    private User[] userList;
    private Recommendation[] recList;
    private Feedback[] feedbackList;
    private int nextPublicId;
    private int nextAdminId;
    private int nextQuizId;
    private int nextFeedbackId;
    private int nextRecId;
    
    //CONSTRUCTOR
    public Database(){
        
    }
    
    //METHODS
    public Quiz[] getQuizList(){
        return this.quizList;
    }
    
    public Quiz getQuiz(int quizId){
        if(this.quizList == null){
            return null;
        }
        for(int i = 0; i < this.quizList.length; i++){
            if(this.quizList[i].getQuizId() == quizId){
                return this.quizList[i];
            }
        }
        return null;
    }
    
    public int addQuiz(int qLength){
        this.nextQuizId = (int)(Math.random() * 100);
        if(this.quizList == null){
            Quiz q = new Quiz(this.nextQuizId, qLength);
            this.quizList = new Quiz[1];
            this.quizList[0] = q;
        }else{
            boolean check = false;
            do{
                this.nextQuizId = (int)(Math.random() * 1000);
                for(int i = 0; i < quizList.length; i++){
                    if(this.nextQuizId == this.quizList[i].getQuizId()){
                        check = true;
                    }
                }
            }while(check);
            Quiz q = new Quiz(this.nextQuizId, qLength);
            int arrLength = this.quizList.length;
            Quiz[] tempArr = new Quiz[arrLength + 1];
            for(int i = 0; i < arrLength; i++){
                tempArr[i] = this.quizList[i];
            }
            tempArr[tempArr.length - 1] = q;
            this.quizList = tempArr;
        }
        return this.quizList.length;
    }
    
    public boolean deleteQuiz(int quizId){
        
        for(int i = 0; i < this.quizList.length; i++){
            if(this.quizList[i].getQuizId()== quizId){
                Quiz[] temp = new Quiz[this.quizList.length-1];
                for(int j = 0; j < temp.length; j++){
                    temp[j] = this.quizList[j];
                    if(this.feedbackList[j] == null){
                        temp[j] = this.quizList[quizList.length -1];
                    }
                }
                this.quizList[i] = null;
                return true;
            }
        }
        return false;
    }
    
    public User getUser(int userId){
        for(int i = 0; i < this.userList.length; i++){
            if(this.userList[i].getUserId() == userId){
                return this.userList[i];
            }
        }
        return null;
    }
    
    public User getUser(String username){
        if(this.userList == null){
            return null;
        }
        for(int i = 0; i < this.userList.length; i++){
            if(this.userList[i].getUsername().equals(username)){
                return this.userList[i];
            }
        }
        return null;
    }
    public int addUser(String username,String password, String adminPass){
        this.nextAdminId = (int)(Math.random() * 1000);
        if(this.userList == null){
            User user = new Admin(this.nextAdminId, username, password);
            this.userList = new User[1];
            this.userList[0] = user;
        }else{
            boolean check = false;
            do{
                this.nextAdminId = (int)(Math.random() * 1000);
                for(int i = 0; i < userList.length; i++){
                    if(this.nextAdminId == this.userList[i].getUserId()){
                        check = true;
                    }
                }
            }while(check);
            User user = new Admin(this.nextAdminId, username, password);
            int arrLength = this.userList.length;
            User[] tempArr = new User[arrLength + 1];
            for(int i = 0; i < arrLength; i++){
                tempArr[i] = this.userList[i];
            }
            tempArr[tempArr.length - 1] = user;
            this.userList = tempArr;
        }
        return this.nextAdminId;
    }
    
    public int addUser(String username,String password){
        this.nextPublicId = (int)(Math.random() * 1000 + 9000);
        if(this.userList == null){
            User user = new Public(this.nextPublicId, username, password);
            this.userList = new User[1];
            this.userList[0] = user;
        }else{
            boolean check = false;
            do{
                this.nextPublicId = (int)(Math.random() * 1000);
                for(int i = 0; i < userList.length; i++){
                    if(this.nextPublicId == this.userList[i].getUserId()){
                        check = true;
                    }
                }
            }while(check);
            User user = new Public(this.nextPublicId, username, password);
            int arrLength = this.userList.length;
            User[] tempArr = new User[arrLength + 1];
            for(int i = 0; i < arrLength; i++){
                tempArr[i] = this.userList[i];
            }
            tempArr[tempArr.length - 1] = user;
            this.userList = tempArr;
        }
        return this.nextPublicId;
    }
    
    public Feedback[] getFeedbackList(){
        return feedbackList;
    }
    
    public int addFeedback(int rating, String feedback, User user){
        this.nextFeedbackId = (int)(Math.random() * 100);
        if(this.feedbackList == null){
            Feedback fb = new Feedback(this.nextFeedbackId, rating, feedback, user);
            this.feedbackList = new Feedback[1];
            this.feedbackList[0] = fb;
        }else{
            boolean check = false;
            do{
                this.nextFeedbackId = (int)(Math.random() * 100);
                for(int i = 0; i < feedbackList.length; i++){
                    if(this.nextFeedbackId == this.feedbackList[i].getFeedbackId()){
                        check = true;
                    }
                }
            }while(check);
            Feedback fb = new Feedback(this.nextFeedbackId, rating, feedback, user);
            int arrLength = this.feedbackList.length;
            Feedback[] tempArr = new Feedback[arrLength + 1];
            for(int i = 0; i < arrLength; i++){
                tempArr[i] = this.feedbackList[i];
            }
            tempArr[tempArr.length - 1] = fb;
            this.feedbackList = tempArr;
        }
        return this.feedbackList.length;
    }
    
    public boolean deleteFeedback(int feedbackId){
        for(int i = 0; i < this.feedbackList.length; i++){
            if(this.feedbackList[i].getFeedbackId()== feedbackId){
                Feedback[] temp = new Feedback[this.feedbackList.length-1];
                this.feedbackList[i] = null;
                for(int j = 0; j < temp.length; j++){
                    temp[j] = this.feedbackList[j];
                    if(this.feedbackList[j] == null){
                        temp[j] = this.feedbackList[feedbackList.length -1];
                    }
                }
                this.feedbackList = temp;
                return true;
                
            }
        }
        return false;
    }
    
    public Recommendation[] getRecList(){
        return this.recList;
    }
    
    public int addRec(String name, String body){
        this.nextRecId = (int)(Math.random() * 200);
        if(this.recList == null){
            Recommendation r = new Recommendation(this.nextRecId, name, body);
            this.recList = new Recommendation[1];
            this.recList[0] = r;
        }else{
            boolean check = false;
            do{
                this.nextRecId = (int)(Math.random() * 200);
                for(int i = 0; i < recList.length; i++){
                    if(this.nextRecId == this.recList[i].getRecId()){
                        check = true;
                    }
                }
            }while(check);
            Recommendation r = new Recommendation(this.nextRecId, name, body);
            int arrLength = this.recList.length;
            Recommendation[] tempArr = new Recommendation[arrLength + 1];
            for(int i = 0; i < arrLength; i++){
                tempArr[i] = this.recList[i];
            }
            tempArr[tempArr.length - 1] = r;
            this.recList = tempArr;
        }
        return this.recList.length;
    }
    public boolean deleteRec(int recId){
        for(int i = 0; i < this.recList.length; i++){
            if(this.recList[i].getRecId()== recId){
                this.recList[i] = null;
                Recommendation[] temp = new Recommendation[this.recList.length-1];
                for(int j = 0; j < temp.length; j++){
                    temp[j] = this.recList[j];
                    if(this.recList[j] == null){
                        temp[j] = this.recList[recList.length -1];
                    }
                }
                this.recList = temp;
                return true;
            }
        }
        
        return false;
    }
}
