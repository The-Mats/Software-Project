package com.example.android_navinside.model;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

import java.io.IOException;
import java.security.GeneralSecurityException;

import javax.inject.Inject;
import javax.inject.Singleton;


@Singleton
public class EncPrefManager {

    private Context context;
    private SharedPreferences sharedPreferences;
    private static final String TOKEN_KEY = "jwt-token";
    private static final String USERID_KEY = "user-id";
    private static final String NAME_KEY = "name";
    private boolean connecToInternet = true;

    @Inject
    public EncPrefManager() {
    }

    public void setContextFromMainActivity(Context context) throws GeneralSecurityException, IOException {
        this.context = context;
        MasterKey mainKey = new MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build();

        sharedPreferences = EncryptedSharedPreferences
                .create(
                        context,
                        "sharedPrefs",
                        mainKey,
                        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
                );
    }

    public void saveToken(String token) {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.putString(TOKEN_KEY, token);
        sharedPrefsEditor.apply();
    }
    public String getToken() {
        return sharedPreferences.getString(TOKEN_KEY, null);
    }
    public void deleteToken() {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.remove(TOKEN_KEY);
        sharedPrefsEditor.apply();
    }
    public void saveUserId(long userID) {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.putLong(USERID_KEY, userID);
        sharedPrefsEditor.apply();
    }
    public long getUserId() {
        return sharedPreferences.getLong(USERID_KEY, -1);
    }
    public void deleteUserId() {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.remove(USERID_KEY);
        sharedPrefsEditor.apply();
    }
    public void saveName(String name) {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.putString(NAME_KEY, name);
        sharedPrefsEditor.apply();
    }
    public String getName() {
        return sharedPreferences.getString(NAME_KEY, null);
    }
    public void deleteName() {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.remove(NAME_KEY);
        sharedPrefsEditor.apply();
    }
    public void deleteAll() {
        SharedPreferences.Editor sharedPrefsEditor = sharedPreferences.edit();
        sharedPrefsEditor.clear();
        sharedPrefsEditor.apply();
    }

    public boolean connectToInternet() {
        return connecToInternet;
    }

    public boolean switchUrl() {
        connecToInternet = !connecToInternet;
        return connecToInternet;
    }


}
