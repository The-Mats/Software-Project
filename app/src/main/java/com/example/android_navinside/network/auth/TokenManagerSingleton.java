package com.example.android_navinside.network.auth;

import com.example.android_navinside.ui.login.data.model.TokenManager;

public class TokenManagerSingleton {
    TokenManager tokenmanager;
    private static final TokenManagerSingleton INSTANCE = new TokenManagerSingleton();
    public static TokenManagerSingleton getInstance() {
        return INSTANCE;
    }
    private TokenManagerSingleton() { }
    public void setTokenManager(TokenManager tokenmanager) {
        this.tokenmanager = tokenmanager;
    }
    public TokenManager getTokenManager() {
        return tokenmanager;
    }
}
