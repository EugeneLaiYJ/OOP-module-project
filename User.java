/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * 
 */
public abstract class User{
    private int userId;
    private String username;
    private String password;
    private int point;
   
    
public User(int userId,String username,String password){
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.point = 0;
    }

 

  
   public int getUserId(){
       return userId;
      
   }
   public String getUsername(){
       return username;
   }
    public String getPassword(){
        return password;
    }
    public void addPoint(int points){
        this.point += points;
    }
    public int getPoint(){
        return point;
    }
}