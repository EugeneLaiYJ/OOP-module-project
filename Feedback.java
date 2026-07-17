/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * @author eugen
 */
public class Feedback {

    private int feedbackId;
    private int rating;
    private String feedback;
    private User user;
    
    public Feedback(int feedbackId, int rating, String feedback, User user){
        this.rating=rating;
        this.feedback=feedback;
        this.user=user;
        this.feedbackId = feedbackId;
    }    
   
    public User getUser(){
        return this.user;
    }
    
    public int getFeedbackId(){
        return feedbackId;
    }
    
    public String getFeedback(){
        return feedback;
    }
    
    public int getRating(){
        return rating;   
    }
}

