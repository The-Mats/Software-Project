package com.example.android_navinside.network.interaction;

import android.util.Log;

import androidx.room.Transaction;

import com.example.android_navinside.persistence.MobileDatabase;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class JobInserter {
    MobileDatabase database;

    public JobInserter(MobileDatabase database) {
        this.database = database;
    }

    @Transaction
    public void insertWrapper(JobWrapper jobWrapper) {
        database.getLocationDao().insertLocation(jobWrapper.getLocation()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getTaskDao().insertTask(jobWrapper.getTask()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getWaypointDao().insertWaypoints(jobWrapper.getNodes()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));


        database.getEdgeDao().insertEdges(jobWrapper.getEdges()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getJobDao().insertJob(jobWrapper.getJob()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getJobLogDao().insertJobLogs(jobWrapper.getJobLogs()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getTaskNodeCrossRefDao().insertTaskNodeCrossRefs(jobWrapper.getTaskNodeCrossRefs()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));
    }
}
