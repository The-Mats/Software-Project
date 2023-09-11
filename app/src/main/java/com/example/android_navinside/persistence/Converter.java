package com.example.android_navinside.persistence;

import androidx.annotation.NonNull;
import androidx.room.ProvidedTypeConverter;
import androidx.room.TypeConverter;

import com.example.android_navinside.model.Edge;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

@ProvidedTypeConverter
public class Converter {

    static JsonAdapter<Edge> jsonEdgeListAdapter = new Moshi.Builder().build().adapter(Types.newParameterizedType(Edge.class));

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

}