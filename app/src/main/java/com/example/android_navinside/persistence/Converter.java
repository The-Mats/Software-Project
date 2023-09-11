package com.example.android_navinside.persistence;

import androidx.annotation.NonNull;
import androidx.room.ProvidedTypeConverter;
import androidx.room.TypeConverter;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.MaintenanceObject;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.User;
import com.example.android_navinside.model.Waypoint;

@ProvidedTypeConverter
public class Converter {
    
}
