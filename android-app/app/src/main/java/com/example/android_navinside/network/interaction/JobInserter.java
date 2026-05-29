package com.example.android_navinside.network.interaction;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.room.Transaction;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;


import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class JobInserter {
    MobileDatabase database;

    MutableLiveData<Boolean> wrapped = new MutableLiveData<Boolean>();

    @Inject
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
                    Completable cNeedUpdate = Completable.complete();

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
                            Log.d("JobInserter","Node was in Database");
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

                    cNeedUpdate = database.getJobDao().updateNeedsSyncUpdate(jobWrapper.getJob().getId(), false);

                    Completable.mergeArray(cLoc,cNode,cTask,cEdge,cJob,cJobLog,cTNCR, cNeedUpdate).subscribe(()-> Log.d("JobInserter","Overall succ"),
                                                                                                throwable ->Log.e("JobInserter","Overall failure", throwable));
                }
            };
            database.runInTransaction(trans);

            wrapped.postValue(true);
        });
        executor.shutdown();

    }

   public JobWrapper getJobWrapperForJobId(Long id) {
       Log.d("TestWrap", "Begin of wrapping");
       Job job = database.getJobDao().findOneJobById(id).blockingGet();
       Task task = database.getTaskDao().findOneTaskById(job.getTaskId()).blockingGet();
       Location location = database.getLocationDao().findOneLocationById(task.getLocationId()).blockingGet();
       List<Node> nodes = database.getTaskNodeCrossRefDao().findAllNodesByTaskId(task.getId()).blockingGet();
       List<JobLog> jobLogs = database.getJobLogDao().findAllJobLogsByJobId(job.getId()).blockingGet();
       List<Edge> edges = database.getEdgeDao().findAllEdgesFromTaskId(task.getId()).blockingGet();
       List<TaskNodeCrossRef> taskNodeCrossRefs = database.getTaskNodeCrossRefDao().findAllTaskNodeCrossrefsByTaskId(task.getId()).blockingGet();
       Log.d("TestWrap", "End of wrapping");
       return new JobWrapper(job, task, location, nodes, jobLogs, edges, taskNodeCrossRefs);
   }

    public Single<JobWrapper> getJobWrapperForJobIdAsSingle(Long id) {
        Observable obs = Observable.<JobWrapper>create(emitter -> {
            JobWrapper jobWrapper = getJobWrapperForJobId(id);
            emitter.onNext(jobWrapper);
            emitter.onComplete();
        }).subscribeOn(Schedulers.io());
        return obs.firstOrError();
    }

    public MutableLiveData<Boolean> getWrapped() {
        return wrapped;
    }
}
