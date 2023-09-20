package com.example.android_navinside.ui.sync;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.core.util.Pair;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import com.example.android_navinside.MainActivity;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.interaction.SpringDateAdapter;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.job.JobService;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.persistence.MobileDatabase;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SyncJob {
    private JobWrapper testWrapper;


    //TODO gucken ob inject so geht

    JobInserter jobInserter;

    JobRepository jobRepository;

    NodeRepository nodeRepository;

    private Long[] edgesToDelete;
    private Long[] nodesToDelete;

    private long taskId;


    private Long jobId;

    private MutableLiveData<Boolean> wrapped = new MutableLiveData<Boolean>();

    private MutableLiveData<Boolean> sended = new MutableLiveData<Boolean>();

    private MutableLiveData<Boolean> deletedNodesAndEdges = new MutableLiveData<Boolean>();

    private MutableLiveData<JobWrapper> wrapperLive = new MutableLiveData<JobWrapper>();


    @Inject
    public SyncJob(JobRepository jobRepository, NodeRepository nodeRepository, MobileDatabase mobileDatabase) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;
        jobInserter = new JobInserter(mobileDatabase);
    }


    @SuppressLint("CheckResult")
    public void syncOnClick(Long jobId) {

        this.jobId = jobId;

        jobInserter.getJobWrapperForJobIdAsSingle(jobId).observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(wrapper -> {
                    this.wrapperLive.setValue(wrapper);
                    sendData(wrapper);
                }).
                subscribeOn(Schedulers.io()).
                subscribe((wrapper) -> Log.d("Sync", "Retrieved JobWrapper from database."),
                        throwable -> Log.e("Sync", "Could not retrieve JobWrapper from database.", throwable));

    }

    public void sendData(JobWrapper jobwrapper) {
        wrapped.setValue(false);
        Call<JobWrapper> result = jobRepository.updateJob(jobwrapper);
        result.enqueue(new Callback<JobWrapper>() {
            @Override
            public void onResponse(Call<JobWrapper> call, Response<JobWrapper> response) {
                Log.d("Sync", "Success");
                taskId = response.body().getTask().getId();
                Long[] edgesToDelete = stringToLong(response.headers().get("edgesToDelete"));
                Long[] nodesToDelete = stringToLong(response.headers().get("nodesToDelete"));
                Log.d("SyncSuccess", response.body().getTask().getName());
                jobInserter.insertWrapper(response.body());

            }

            @Override
            public void onFailure(Call<JobWrapper> call, Throwable t) {
                //sended.setValue(false);
                //edgesToDelete = stringToLong("20");
                //nodesToDelete = stringToLong("47");
                //jobInserter.insertWrapper(testWrapper);
                //Log.d("Sync", "Kommich hier an?");
                Log.d("SyncFailure", t.getMessage());


            }
        });
    }

    public MutableLiveData<Boolean> getWrapped() {
        return wrapped;
    }

    public JobWrapper getWrapper() {
        return wrapperLive.getValue();
    }

    public MutableLiveData<JobWrapper> getWrapperLive() {
        return wrapperLive;
    }

    private Long[] stringToLong(String string) {
        String[] substrings = string.split(",");
        Long[] result = new Long[substrings.length];
        for( int i = 0; i < substrings.length; i++) {
            result[i] = Long.parseLong(substrings[i].trim());
        }
        return result;
    }

    public void deleteEdgesAndNodes() {
        Log.d("Sync", edgesToDelete[0].toString());
        Completable edges = Completable.complete();
        Completable nodes = Completable.complete();
        Completable temp = Completable.complete();
        Completable sync = jobRepository.updateNeedsSyncUpdateByTaskIdInDatabase(taskId, false);
        for (Long edgeId : this.edgesToDelete) {
            temp = jobRepository.deleteEdgeByIdInDatabase(edgeId,this.jobId);
            Log.d("DeleteEdge", edgeId.toString());
            edges = Completable.mergeArray(edges,temp);
        }
        for (Long nodeId : this.nodesToDelete) {
            temp = nodeRepository.deleteNodeFromDatabase(this.taskId, nodeId);
            Log.d("DeleteNode", nodeId.toString());
            nodes = Completable.mergeArray(nodes,temp);
        }
        Completable.mergeArray(edges,nodes,sync).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(()->{Log.d("Sync", "Success");},throwable -> {Log.e("Sync", "No Success", throwable);});
        deletedNodesAndEdges.setValue(true);
        Log.d("Sync", "Deleted");

    }

    public MutableLiveData<Boolean> getDeletedNodesAndEdges() {
        return deletedNodesAndEdges;
    }

    public JobInserter getJobInserter() {
        return jobInserter;
    }

    public void setJobWrapper(JobWrapper testWrapper) {
        this.testWrapper = testWrapper;
    }
 }
