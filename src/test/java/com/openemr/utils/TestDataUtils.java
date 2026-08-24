package com.openemr.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class TestDataUtils {
    
    private static final Random random = new Random();
    private static final ConfigManager config = ConfigManager.getInstance();
    
    public static String getValidUsername() {
        return config.getUsername();
    }
    
    public static String getValidPassword() {
        return config.getPassword();
    }
    
    public static String getInvalidUsername() {
        return "invalid_user_" + getCurrentTimestamp();
    }
    
    public static String getInvalidPassword() {
        return "invalid_pass_" + getCurrentTimestamp();
    }
    
    public static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }
    
    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            result.append(characters.charAt(random.nextInt(characters.length())));
        }
        
        return result.toString();
    }
    
    public static String generateRandomEmail() {
        return "test_" + generateRandomString(8) + "@example.com";
    }
    
    public static String generateRandomPatientId() {
        return "PAT_" + getCurrentTimestamp() + "_" + random.nextInt(1000);
    }
    
    public static class Credentials {
        private final String username;
        private final String password;
        
        public Credentials(String username, String password) {
            this.username = username;
            this.password = password;
        }
        
        public String getUsername() {
            return username;
        }
        
        public String getPassword() {
            return password;
        }
    }
    
    public static Credentials getValidCredentials() {
        return new Credentials(getValidUsername(), getValidPassword());
    }
    
    public static Credentials getInvalidCredentials() {
        return new Credentials(getInvalidUsername(), getInvalidPassword());
    }
}
