
package com.bankingsystem.auth;

public class AuthController {
    private LoginService service = new LoginService();
    public boolean login(String u, String p) {
        return service.authenticate(u, p);
    }
}
