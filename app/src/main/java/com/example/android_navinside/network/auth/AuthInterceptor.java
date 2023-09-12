package com.example.android_navinside.network.auth;

import android.util.Log;

import com.example.android_navinside.ui.login.data.model.TokenManager;

import androidx.annotation.NonNull;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor{

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {

        Request request = chain.request();

        TokenManagerSingleton.getInstance().getTokenManager().saveToken("unser token");

        //TODO: Siehe TODO im LoginViewModel login()
        String token = TokenManagerSingleton.getInstance().getTokenManager().getToken();

        //TokenManager tokenManager = TokenManagerSingleton.getInstance().getTokenManager();

        //TODO: überprüfen, ob die die Methoden in der Condition so benutzt werden können

        if (token != null) {
            Request newRequest = request.
                   newBuilder().
                    header("Authorization", "Bearer " + token).
                    build();
            Log.d("Interceptor Error","Hat versucht Token einzufügen");
            return chain.proceed(request);//chain.proceed(newRequest);
        } else {
            return chain.proceed(request);
        }

        //TODO: Vermutlich unnötig für nicht auslaufende Tokens

        //if (token == null || token == "") {
        //    Request newRequest = request.
        //            newBuilder().
        //            header("Authorization", "Bearer " + token).
        //            build();
        //    Response response = chain.proceed(newRequest);
        //    if (response.code() == 401) {
        //        //
        //        //für auslaufende Tokens: return refreshToken();
        //    } else {
        //        return response;
        //    }
        //} else {
        //    //für auslaufende Tokens: refreshToken();
        //}
        //return chain.proceed(request);
    }

    //TODO: sollte man auslaufende Token brauchen, muss diese Methode implementiert werden
    //private Response refreshToken() throws IOException {
    //
    //    return null;
    //}
}
