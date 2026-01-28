package com.auth;
public class UserSession {
    
    private static UserSession instance;
    
    private String username;
    private String role; 
    
    private UserSession() {}
    
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }
    
    public void login(String username, String role) {
        this.username = username;
        this.role = role;
    }
    
    public void logout() {
        this.username = null;
        this.role = null;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getRole() {
        return role;
    }
    
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
    
    public boolean isLoggedIn() {
        return username != null && role != null;
    }
}

