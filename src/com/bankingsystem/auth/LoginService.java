
package com.bankingsystem.auth;

public class LoginService {
    public boolean authenticate(String user, String pass) {
        return user.equals("admin") && pass.equals("admin");
    }
}
