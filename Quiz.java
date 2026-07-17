/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * @author eugen
 */
public class Quiz {
    private int quizId;
    private int quizLength;
    private Question[] questionList; 
    private int totalPoints;

    public Quiz(int quizId, int quizLength) {
        this.quizId = quizId;
        this.quizLength = quizLength;
        this.questionList = new Question[quizLength];
        for(int i = 0; i < this.questionList.length; i++){
            this.questionList[i] = new Question();
        }
    }
    
    public int getQuizId() {
        return this.quizId;
    }

    public int getQuizLength() {
        return this.quizLength;
    }

    public int getTotalPoints() {
        return this.totalPoints;
    }
    public int getMaxScore(){
        int total = 0;
        for(int i = 0; i < questionList.length; i++){
            total = this.questionList[i].getPoints();
        }
        return total;
    }
    public Question getQuestion(int qNum){
        return questionList[qNum -1];
    }
    
    public void setQuizLength(int quizLength) {
        this.quizLength = quizLength;
        Question[] temp = new Question[quizLength];
        if(temp.length >= this.questionList.length){
            for(int i = 0; i < this.questionList.length; i++){
                temp[i] = this.questionList[i];
            }
            for(int i = this.questionList.length; i < temp.length; i++){
                temp[i] = new Question();
            }
            this.questionList = temp;
        }else{
            for(int i = 0; i < temp.length; i++){
                temp[i] = this.questionList[i];
            }
            this.questionList = temp;
        }
    }

    public boolean addQuestion(String question, String[] answers, int answerKey, int points) {
        if(questionList == null){
            this.questionList = new Question[1];
            this.questionList [0] = new Question(question,answers,answerKey,points);
            return true;
        }
       for(int i = 0; i < questionList.length; i++){
           if (this.questionList [i] == null){
           this.questionList [i] = new Question(question,answers,answerKey,points);
              return true;     
                      
           }
       }
        return false;
    }
  
    public int editQuestion (int questionNum, String question){
        this.questionList[questionNum -1].setProblem(question);
        return questionNum;
    }
    public boolean editAnswers(int questionNum,String[] answers){
       this.questionList[questionNum -1].setAnswers(answers);
       return true;
    }
     public int editAnswerKey(int questionNum,int answerKey){
        this.questionList[questionNum -1].setAnswerKey(answerKey);
        return questionNum;
    }
}
