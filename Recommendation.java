/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_final;

/**
 *
 * @author eugen
 */
public class Recommendation {
    private int recId;
    private String name;
    private String body;
    
    public Recommendation(int recId, String name, String body){
        this.recId = recId;
        this.name = name;
        this.body = body;
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getRecId(){
        return this.recId;
    }
    
    public String getBody(){
        return this.body;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setBody(String body){
        this.body = body;
    }
}
