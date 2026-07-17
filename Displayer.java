/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;
import java.util.Scanner;
/**
 *
 * @author eugen
 */
public class Displayer {
    Scanner sc = new Scanner(System.in);
    public void editQuizMenu(BackEnd be){
        System.out.println("----------EDIT QUIZ-----------");
        if(be.getQuizList() != null){
            for(int i = 1; i <= be.getQuizList().length; i ++){
                System.out.println(i + ". QUIZ " + i);
            }
        }
        System.out.println("0. EXIT");
        System.out.print("option: ");
        int opt = sc.nextInt();
        sc.nextLine();
        if(0 < opt && opt <= be.getQuizList().length){
            System.out.println("--------EDIT QUESTION---------");
            Quiz currQuiz = be.getQuizList()[opt - 1];
            for(int i = 1; i <= currQuiz.getQuizLength(); i ++){
                System.out.println("Q" + i + ". " + currQuiz.getQuestion(i).getProblem());
                System.out.println(currQuiz.getQuestion(i).getPoints() + " points");
                System.out.println("");
                String[] ansList = currQuiz.getQuestion(i).getAnswers();
                if(ansList != null){
                    for(int j = 0; j < ansList.length;j++){
                        System.out.println((j + 1) +". " + ansList[j]);
                    }
                }else{
                    System.out.println("no list of answers yet");
                }
                System.out.println("Correct answer: " + (currQuiz.getQuestion(i).getAnswerKey() + 1));
                System.out.println("-----------------------------------------------");
            }
            int qLength;
            int qNum;
            do{
                while(true){
                    System.out.print("Edit quiz length (0 to to make no change): ");
                    qLength = sc.nextInt();
                    sc.nextLine();
                    if(qLength >= 0){
                        break;
                    }else{
                        System.out.println("invalid length!");
                    }
                }
                be.editQuiz(currQuiz.getQuizId(), 0, qLength, null, null, 0, 0);
                while(true){
                    System.out.print("Edit which question (0 to exit): ");
                    qNum = sc.nextInt();
                    sc.nextLine();
                    if(0 > qNum || qNum > currQuiz.getQuizLength()){
                        System.out.println("invalid question number");
                    }else{
                        break;
                    }
                }
                if(qNum == 0){
                    break;
                }
                System.out.print("Edit problem: ");
                String qProblem = sc.nextLine();
                System.out.println("EDIT ANSWERS");
                int listLength;
                while(true){
                System.out.print("How many options: ");
                    listLength = sc.nextInt();
                    sc.nextLine();
                    if(listLength < 0){
                        System.out.println("invalid number of options");
                    }else{
                        break;
                    }
                }
                String[] qAns = new String[listLength];
                for(int i = 0; i < qAns.length; i++){
                    System.out.print("Option " + (i + 1) + ": ");
                    qAns[i] = sc.nextLine();
                }
                System.out.print("correct option: ");
                int ansKey = sc.nextInt();
                System.out.print("how many points: ");
                int qPoints = sc.nextInt();
                be.editQuiz(currQuiz.getQuizId(), qNum, qLength, qProblem, qAns, ansKey - 1, qPoints);
            }while(qNum != 0);
        }
    }
    
    public void displayRecommendation(BackEnd be){
        System.out.println("--------RECOMMENDATIONS-------");
        Recommendation[] recList = be.getRecList();
        if(recList == null || recList.length == 0){
            System.out.println("no recommendations available at the moment");
            return;
        }else{
            for(int i =0; i < recList.length; i++){
                
                System.out.println((i+1) + ". " + recList[i].getName());
                String body = recList[i].getBody();
                String[] tempArr1 = body.split(" ");
                int num1 = 15;
                int num2 = tempArr1.length/num1;
                int count = 0;
                for(int j = 1; j <= num2 ; j++){
                    for(int k =1; k <= num1; k++){
                    System.out.print(tempArr1[count] + " ");
                    count++;
                    }
                    System.out.println("");
                }
                for(int j = num2 * num1; j < tempArr1.length; j++){
                    System.out.print(tempArr1[j] + " ");
                }
                System.out.println("");
                System.out.println("------------------------------");   
            }
        }
    }
    
    public void displayFeedback(BackEnd be){
        System.out.println("--------FEEDBACK-------");
        Feedback[] feedbackList = be.getFeedbackList();
        if(feedbackList == null || feedbackList.length == 0){
            System.out.println("no Feedback available at the moment, you can be the first!");
            return;
        }else{
            for(int i =0; i < feedbackList.length; i++){
                System.out.println((i + 1) + ". From: " + feedbackList[i].getUser().getUsername());
                System.out.println(feedbackList[i].getRating() + " star review");
                String body = feedbackList[i].getFeedback();
                String[] tempArr1 = body.split(" ");
                int num1 = 15;
                int num2 = tempArr1.length/num1;
                int count = 0;
                for(int j = 1; j <= num2 ; j++){
                    for(int k =1; k <= num1; k++){
                        System.out.print(tempArr1[count] + " ");
                        count++;
                    }
                    System.out.println("");
                }
                for(int j = num2 * num1; j < tempArr1.length; j++){
                    System.out.print(tempArr1[j] + " ");
                }
                    System.out.println("");
                    System.out.println("------------------------------");
            }
        }
        
    }
    public void displayProfile(BackEnd be){
        User user = be.getCurrUser();
        System.out.println("-----------PROFILE------------");
        System.out.println("username: " + user.getUsername());
        System.out.println("userId  : " + user.getUserId());
        System.out.println("points  : " + user.getPoint());
    }
}
