package de.navinside.restController.pojo;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoggedInUser {
    private long userId;
    private String displayName;
    private String token;

    public LoggedInUser(long userId, String displayName, String token){
        this.userId = userId;
        this.displayName = displayName;
        this.token = token;
    }
}