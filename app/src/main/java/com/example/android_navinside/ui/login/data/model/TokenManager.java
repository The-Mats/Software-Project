package com.example.android_navinside.ui.login.data.model;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.rxjava3.RxPreferenceDataStoreBuilder;
import androidx.datastore.rxjava3.RxDataStore;
import androidx.datastore.preferences.core.PreferencesKeys;

import java.util.Map;

import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;


public class TokenManager {

    Context context;
    private RxDataStore<Preferences> dataStore;
    private static final String KEY = "jwt-token";

    private Preferences pref_error = new Preferences() {
        @Override
        public <T> boolean contains(@NonNull Key<T> key) {
            return false;
        }

        @Nullable
        @Override
        public <T> T get(@NonNull Key<T> key) {
            return null;
        }

        @NonNull
        @Override
        public Map<Key<?>, Object> asMap() {
            return null;
        }
    };

    //private String TOKEN_KEY = stringPreferencesKey("jwt_token");

    public TokenManager(Context context) {
        this.context = context;
        RxDataStore<Preferences> dataStore =
                new RxPreferenceDataStoreBuilder(context, /*name=*/ "settings").build();

    }

    public String getToken() {
        Preferences.Key<String> PREF_KEY = PreferencesKeys.stringKey(KEY);
        Flowable<String> value = dataStore.data().map(prefs -> prefs.get(PREF_KEY));
        //Single<String> value = dataStore.data().firstOrError().map(prefs -> prefs.get(PREF_KEY)).onErrorReturnItem("null");
        return value.toString();
    }

    public boolean saveToken(String newtoken) {
        boolean returnvalue;
        Preferences.Key<String> PREF_KEY = PreferencesKeys.stringKey(KEY);
        Single<Preferences> updateResult =  dataStore.updateDataAsync(prefsIn -> {
            MutablePreferences mutablePreferences = prefsIn.toMutablePreferences();
            mutablePreferences.set(PREF_KEY, newtoken);
            return Single.just(mutablePreferences);
        }).onErrorReturnItem(pref_error);
        returnvalue = updateResult.blockingGet() != pref_error;
        return returnvalue;
    }

    public void deleteToken() {
        //TODO
    }
}
