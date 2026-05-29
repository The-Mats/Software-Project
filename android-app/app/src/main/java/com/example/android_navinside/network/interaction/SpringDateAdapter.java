package com.example.android_navinside.network.interaction;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SpringDateAdapter {
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");

    @ToJson
    String dateToJson(Date date) {
        if (date == null) {
            return null;
        }
        return dateFormat.format(date);
    }

    @FromJson
    Date dateFromJson(String date) throws ParseException {
        if (date == null || date.isEmpty()) {
            return null;
        }
        return dateFormat.parse(date);
    }
}
