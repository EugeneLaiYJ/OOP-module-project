/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * @author eugen
 */
public class Question{
     private String problem;
     private String[] answers;
     private int answerKey;
     private int points;
     public Question(){
            
     }
     public Question(String problem, String[] answers, int answerKey, int points){
            this.problem = problem;
            this.answers = answers;
            this.answerKey = answerKey;
            this.points = points;
     }
     public String getProblem(){
            return problem;
     }
     public String[] getAnswers(){
            return answers;
     }
     public int getAnswerKey(){
            return answerKey;
     }
    public int getPoints(){
            return points;
     }
    public void setPoints(int points){
        this.points = points;
    }
     public void setProblem(String problem){
            this.problem = problem;
      }
     public void setAnswers(String[] answers){
            this.answers = answers;
     }
     public void setAnswerKey( int answerKey){
            this.answerKey = answerKey;
     }
     public boolean checkAnswer(int userInput){
            if (userInput == answerKey){
                return true;
            }
                return false;
     }
}

