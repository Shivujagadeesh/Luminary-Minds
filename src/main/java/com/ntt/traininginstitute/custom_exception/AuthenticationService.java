package com.ntt.traininginstitute.custom_exception;

public class AuthenticationService {
    public void authenticateUser(String userId, String password) {
       
        boolean isValidUserId = validateUserId(userId);
        boolean isValidPassword = validatePassword(password);

        if (!isValidUserId || !isValidPassword) {
            throw new InvalidUserCredentialsException("Invalid user ID or password.");
        }

       
    }

    private boolean validateUserId(String userId) {
        
        return "validUserId".equals(userId);
    }

    private boolean validatePassword(String password) {
        
        return "validPassword".equals(password);
    }
}
