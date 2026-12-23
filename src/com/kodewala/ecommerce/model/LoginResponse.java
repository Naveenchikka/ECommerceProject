package com.kodewala.ecommerce.model;

public class LoginResponse {

    private boolean loggedIn;
    private int customerId;

    public LoginResponse(boolean loggedIn, int customerId) {
        this.loggedIn = loggedIn;
        this.customerId = customerId;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public int getCustomerId() {
        return customerId;
    }
}
