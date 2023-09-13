package com.example.android_navinside.network.auth;

import com.example.android_navinside.ui.login.data.model.LoggedInUserManager;

public class LoggedInUserManagerSingleton {
    LoggedInUserManager loggedInUserManager;
    private static final LoggedInUserManagerSingleton INSTANCE = new LoggedInUserManagerSingleton();
    public static LoggedInUserManagerSingleton getInstance() {
        return INSTANCE;
    }
    private LoggedInUserManagerSingleton() { }
    public void setLoggedInUserManager(LoggedInUserManager loggedInUserManager) {
        this.loggedInUserManager = loggedInUserManager;
    }
    public LoggedInUserManager getLoggedInUserManager() {
        return loggedInUserManager;
    }
}
