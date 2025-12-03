/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studiomusicapp.util;
import studiomusicapp.model.User;
/**
 *
 * @author MyBook Hype AMD
 */
public class SessionManager {
    private static SessionManager instance;
    private User currentUser;

    private SessionManager(){}

    public static SessionManager getInstance(){
        if(instance == null){
            instance = new SessionManager();
        }
        return instance;
    }

    public void setCurrentUser(User user){
        this.currentUser = user;
    }

    public User getCurrentUser(){
        return currentUser;
    }

    public boolean isLoggedIn(){
        return currentUser != null;
    }

    public boolean isAdmin(){
        return currentUser != null && currentUser.getRoleId() == 1;
    }

    public boolean isUser(){
        return currentUser != null && currentUser.getRoleId() == 2;
    }

    public void logout(){
        currentUser = null;
    }
}
