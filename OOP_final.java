/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop_final;
import java.util.Scanner;
/**
 *
 * 
 */
public class OOP_final {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BackEnd be = new BackEnd();
        Scanner sc = new Scanner(System.in);
        Displayer d = new Displayer();
        int LogInOpt;
        // TODO code application logic here
        do{
            //================LOGIN PAGE===========================
            System.out.println("------------------------------");
            System.out.println("1. REGISTER ADMIN");
            System.out.println("2. REGISTER PUBLIC");
            System.out.println("3. LOGIN");
            System.out.println("0. EXIT");
            System.out.print("Option: ");
            LogInOpt =  sc.nextInt();
            sc.nextLine();
            switch(LogInOpt){
                case 0:
                    System.out.println("Thank you for using");
                    break;
                    
                case 1:
                    System.out.println("-----------REGISTER-----------");
                    System.out.print("Username: ");
                    String username = sc.nextLine();
                    System.out.print("password: ");
                    String password = sc.nextLine();
                    System.out.print("admin pass: ");
                    String adminPass = sc.nextLine();
                    boolean isRegSuccess = be.register(username, password, adminPass);
                    if(isRegSuccess){
                        System.out.println("Your account has been succcessfully created!"); 
                    }else{
                        System.out.println("Unable to create admin account");
                    }
                    break;
                    
                case 2:
                    System.out.println("-----------REGISTER-----------");
                    System.out.print("Username: ");
                    username = sc.nextLine();
                    System.out.print("password: ");
                    password = sc.nextLine();
                    isRegSuccess = be.register(username, password);
                    if(isRegSuccess){
                        System.out.println("Your account has been succcessfully created!"); 
                    }else{
                        System.out.println("The account with your username already exists!");
                    }
                    break;
                    
                case 3:
                    System.out.println("------------LOG IN------------");
                    System.out.print("Username: ");
                    username = sc.nextLine();
                    System.out.print("password: ");
                    password = sc.nextLine();
                    boolean isLoginSuccess = be.logIn(username, password);
                    if(isLoginSuccess){
                        System.out.println("login successful to " + be.getCurrUser().getUserId());
                    }else{
                        System.out.println("username or password incorrect");
                    }
                    break;
                default: 
                    System.out.println("Invalid option!");
                    break;
            }
            //=======================MAIN MENU============================
            int mainMenuOpt = 0;
            do{
                if(be.getCurrUser() != null){
                    System.out.println("----------MAIN MENU-----------");
                    System.out.println("1. PLAY QUIZ");
                    System.out.println("2. RECOMMENDATIONS");
                    System.out.println("3. FEEDBACK");
                    System.out.println("4. PROFILE");
                    if(be.getCurrUser() instanceof Admin){
                        System.out.println("5. EDITOR MODE");
                    }
                    System.out.println("0. LOG OUT");
                    System.out.print("Option: ");
                    mainMenuOpt = sc.nextInt();
                    sc.nextLine();
                    switch(mainMenuOpt){
                        case 0:
                            System.out.println("Logging out of " + be.getCurrUser().getUsername());
                            be.LogOut();
                            break;
                        case 1:
                            //=====================QUIZ MENU====================
                            int quizOpt;
                            System.out.println("-------------QUIZES-----------");
                            if(be.getQuizList() == null){
                                System.out.println("no quizes available!");
                                break;
                            }
                            for(int i = 1; i <= be.getQuizList().length; i ++){
                                System.out.println(i + ". QUIZ " + i);
                            }
                            System.out.println("0. EXIT");
                            System.out.print("Option: ");
                            quizOpt = sc.nextInt();
                            sc.nextLine();
                            if(quizOpt == 0){
                                
                            }else if(0 < quizOpt && quizOpt <= be.getQuizList().length){
                                be.playQuiz(be.getQuizList()[quizOpt-1].getQuizId());
                            }else{
                                System.out.println("Invalid option!");
                            }
                            break;
                            
                        case 2:
                            d.displayRecommendation(be);
                            break;
                            
                        case 3:
                            d.displayFeedback(be);
                            System.out.println("would you like to add feedback: ");
                            System.out.println("1. ADD FEEDBACK");
                            System.out.println("0. EXIT");
                            System.out.print("option: ");
                            int fbOpt = sc.nextInt();
                            sc.nextLine();
                            
                                if(fbOpt == 0){
                                    break;
                                }else if(fbOpt == 1){
                                int rating;
                                while(true){
                                    System.out.print("rating out 1 to  5: ");
                                    rating = sc.nextInt();
                                    sc.nextLine();
                                    if(0 < rating && rating <= 5){
                                        break;
                                    }else{
                                        System.out.println("invalid rating!");
                                    }
                                }
                                System.out.print("give us a feedback on the site: ");
                                String feedback = sc.nextLine();
                                be.sendFeedback(rating, feedback);
                            }else{
                                System.out.println("invalid option!");
                            } 
                            break;
                        case 4: 
                            d.displayProfile(be);
                            break;
                            
                        case 5:
                            if(be.getCurrUser() instanceof Public){
                                System.out.println("invalid option!");
                                break;
                            }
                            //=====================EDITOR MENU====================
                            System.out.println("----------EDIT MENU-----------");
                            System.out.println("1. ADD QUIZ");
                            System.out.println("2. EDIT QUIZ");
                            System.out.println("3. EDIT RECOMMENDATIONS");
                            System.out.println("4. EDIT FEEDBACK");
                            System.out.println("0. EXIT");
                            System.out.print("Option: ");
                            int editOpt = sc.nextInt();
                            sc.nextLine();
                            switch(editOpt){
                                case 1: 
                                    System.out.print("Length of quiz: ");
                                    int quizLength = sc.nextInt();
                                    be.addQuiz(quizLength);
                                    break;
                                    
                                case 2:
                                    d.editQuizMenu(be);
                                    break;
                                    
                                case 3: 
                                    d.displayRecommendation(be);
                                    System.out.println("1. ADD RECOMMENDATION");
                                    System.out.println("2. EDIT RECOMMENDATION");
                                    System.out.println("3. DELETE RECOMMENDATION");
                                    System.out.println("0. EXIT");
                                    System.out.print("option: ");
                                    int opt = sc.nextInt();
                                    sc.nextLine();
                                    if(opt == 1){
                                        System.out.println("------ADD RECOMMENDATION-------");
                                        System.out.print("name: ");
                                        String name = sc.nextLine();
                                        System.out.print("body text: ");
                                        String body = sc.nextLine();
                                        be.addRecommendation(name, body);
                                    }else if(opt == 2){
                                        System.out.println("------EDIT RECOMMENDATION------");
                                        int recOpt;
                                        String name;
                                        String body;
                                        while(true){
                                            System.out.print("which recommendation(0 to exit): ");
                                            recOpt = sc.nextInt();
                                            sc.nextLine();
                                            if(recOpt == 0){
                                                break;
                                            }else if(recOpt > 0 && recOpt <= be.getRecList().length){
                                                System.out.print("name: ");
                                                name = sc.nextLine();
                                                System.out.print("body text: ");
                                                body = sc.nextLine();
                                                be.editRecommendation(recOpt, name, body);
                                                break;
                                            }else{
                                                System.out.println("invalid option");
                                            }
                                        }
                                    }else if(opt == 3){
                                        int delOpt;
                                        while(true){
                                            System.out.print("delete: ");
                                            delOpt = sc.nextInt();
                                            sc.nextLine();
                                            if(delOpt == 0){
                                                break;
                                            }else if(delOpt > 0 && delOpt <= be.getRecList().length){
                                                be.deleteRecommendation(be.getRecList()[delOpt-1].getRecId());
                                                break;
                                            }else{
                                                System.out.println("invalid option!");
                                            }
                                        }
                                    }else{
                                        System.out.println("invalid option!");
                                    }
                                    
                                    break;
                                    
                                case 4:
                                    System.out.println("-------EDIT FEEDBACK--------");
                                    d.displayFeedback(be);
                                    System.out.print("delete which one(0 to exit): ");
                                    while(true){
                                        int delOpt = sc.nextInt();
                                        if(delOpt == 0){
                                            break;
                                        }else if(0 > delOpt || delOpt > be.getFeedbackList().length){
                                            System.out.println("invalid option!");
                                        }else{
                                            be.deleteFeedback(be.getFeedbackList()[delOpt-1].getFeedbackId());
                                            System.out.println("Feedback " + delOpt + " has been deleted");
                                            break;
                                        }
                                    }
                                    break;
                                    
                            }
                            break;
                            
                            
                        default:
                            System.out.println("Invalid option!");
                            break;
                    }
                }
            }while(mainMenuOpt != 0);
        }while(LogInOpt != 0);
    }
    
}
