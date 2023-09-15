package com.example.android_navinside.network.interaction;

import android.util.Log;

import androidx.room.Transaction;

import com.example.android_navinside.model.Node;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class JobInserter {
    MobileDatabase database;

    public JobInserter(MobileDatabase database) {
        this.database = database;
    }


    public void insertWrapper(JobWrapper jobWrapper) {

        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(()->{
            Runnable trans = new Runnable() {
                @Override
                public void run() {
                    Completable cLoc = Completable.complete();
                    Completable cTask = Completable.complete();
                    Completable cNode = Completable.complete();
                    Completable cEdge = Completable.complete();
                    Completable cJob = Completable.complete();
                    Completable cJobLog = Completable.complete();
                    Completable cTNCR = Completable.complete();

                    int locUpd = database.getLocationDao().updateLocationReturnInt(jobWrapper.getLocation());
                    if (locUpd == 0){
                        Log.d("JobInserter","Location wasn't in Database needs Insert");
                        cLoc = database.getLocationDao().insertLocation(jobWrapper.getLocation());
                    }
                    int taskUpd = database.getTaskDao().updateTaskReturnInt(jobWrapper.getTask());
                    if (taskUpd == 0){
                        Log.d("JobInserter","Task wasn't in Database needs Insert");
                        cTask = database.getTaskDao().insertTask(jobWrapper.getTask());
                    }
                    for (Node node : jobWrapper.getNodes()){
                        int nodeUpd = database.getNodeDao().updateNodeReturnInt(node);
                        if(nodeUpd==0) {
                            Log.d("JobInserter","Node wasn't in Database needs Insert");
                            Completable temp = Completable.complete();
                            temp = database.getNodeDao().insertNode(node);
                            cNode = Completable.mergeArray(cNode,temp);
                        }else{
                            Log.d("JobInserter","Node was in Database needs Insert");
                        }
                    }
                    // Edges can always be inserted because its not the foreignkey of another entity
                    cEdge = database.getEdgeDao().insertEdges(jobWrapper.getEdges());

                    int jobUpd = database.getJobDao().updateJobReturnInt(jobWrapper.getJob());
                    if(jobUpd==0){
                        cJob = database.getJobDao().insertJob(jobWrapper.getJob());
                    }
                    // JobLogs can always be inserted because its not the foreignkey of another entity
                    cJobLog = database.getJobLogDao().insertJobLogs(jobWrapper.getJobLogs());

                    // TaskNodeCrossRefs can always be inserted because its not the foreignkey of another entity
                    cTNCR = database.getTaskNodeCrossRefDao().insertTaskNodeCrossRefs(jobWrapper.getTaskNodeCrossRefs());

                    Completable.mergeArray(cLoc,cTask,cNode,cEdge,cJob,cJobLog,cTNCR).subscribe(()-> Log.d("JobInserter","Overall succ"),
                                                                                                throwable ->Log.e("JobInserter","Overall failure", throwable));
                }
            };
            database.runInTransaction(trans);
        });

        /*
        database.getLocationDao().insertLocation(jobWrapper.getLocation()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getTaskDao().insertTask(jobWrapper.getTask()).subscribeOn(Schedulers.io())
                .subscribe(() -> Log.d("Database", "Updated database."),
                        throwable -> Log.e("Database", "Could not update database.", throwable));

        database.getNodeDao().insertNodes(jobWrapper.getNodes()).subscribeOn(Schedulers.io())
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
         */

    }
}
