package com.example.android_navinside.ui.sync;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import kotlin.Result;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SyncJobs {

    JobInserter jobInserter;

    JobRepository jobRepository;

    NodeRepository nodeRepository;

    private List<JobWrapper> wrappers = new ArrayList<JobWrapper>();

    private int sizeChecker = -1;

    // each use it will be inverted
    private MutableLiveData<Boolean> wrapped = new MutableLiveData<Boolean>(true);

    private MutableLiveData<Boolean> sent = new MutableLiveData<Boolean>();

    private MutableLiveData<Boolean> deletedDatabase = new MutableLiveData<Boolean>();

    private MutableLiveData<List<JobWrapper>> wrapperListLive = new MutableLiveData<List<JobWrapper>>(new ArrayList<>());

    @Inject
    public SyncJobs(JobRepository jobRepository, NodeRepository nodeRepository, MobileDatabase mobileDatabase) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;
        jobInserter = new JobInserter(mobileDatabase);
    }


    @SuppressLint("CheckResult")
    public void syncOnClick() {

        jobRepository.findAllJobsThatNeedsSyncFromDatabase().
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(jobIdList -> {
                    sizeChecker = jobIdList.size();
                    for (Long id : jobIdList) {
                            jobInserter.getJobWrapperForJobIdAsSingle(id).observeOn(AndroidSchedulers.mainThread()).
                                    doAfterSuccess(jobWrapper -> {
                                        wrappers.add(jobWrapper);
                                        if(jobIdList.size() == wrappers.size()) {
                                            wrapped.setValue(!wrapped.getValue());
                                        }
                                    }).
                                    subscribeOn(Schedulers.io()).
                                    subscribe((jobWrapper) -> Log.d("SyncJobs", "Job aus DB geladen"),
                                            throwable -> Log.e("SyncJobs","Job nicht aus DB geladen"));
                    }
                    if(jobIdList.size() == 0){
                        Log.d("SyncJobs", "JobIdList was empty");
                        wrapped.setValue(!wrapped.getValue());
                    }
                }).
                subscribeOn(Schedulers.io()).
                subscribe(jobIdList -> Log.d("SyncJobs", "Jobliste aus DB geladen"),
                        throwable -> Log.e("SyncJobs","Jobliste nicht aus DB geladen"));

    }

    public void sendJobs() {
        if (sizeChecker < 0 ){
            // Do nothing
            Log.d("SyncJobs", "Blocked update");
        } else {
            Log.d("SyncJobs", "update" + sizeChecker);
            sizeChecker = -1;
            Call<List<JobWrapper>> result = jobRepository.updateJobs(wrappers);

            result.enqueue(new Callback<List<JobWrapper>>() {
                @Override
                public void onResponse(Call<List<JobWrapper>> call, Response<List<JobWrapper>> response) {
                    //Log.d("SyncSuccess", response.body().size() + "");
                    if(response.body() == null) {
                        //Do nothing
                        Log.d("SyncJobs","response body is empty");
                    } else {
                        ExecutorService executor = Executors.newSingleThreadExecutor();
                        executor.execute(()-> {
                            jobRepository.deleteWholeDatabase();

                            for(JobWrapper jobWrapper: response.body()) {
                                jobInserter.insertWrapper(jobWrapper);

                            }
                        });
                        executor.shutdown();
                        wrapperListLive.setValue(new ArrayList<>());
                        List<JobWrapper> temp = new ArrayList<>();
                        for(JobWrapper jobWrapper: response.body()) {
                            jobInserter.insertWrapper(jobWrapper);
                            temp = wrapperListLive.getValue();
                            temp.add(jobWrapper);
                            wrapperListLive.setValue(temp);
                        }
                    }
                    sent.setValue(true);
                }

                @Override
                public void onFailure(Call<List<JobWrapper>> call, Throwable t) {
                    Log.d("SyncJobs","OnFailure : "+ t.getMessage());
                    sent.setValue(false);
                    Log.d("Failure", "Failure");
                    Log.d("Failure", t.getMessage());
                }
            });
        }
    }


    public MutableLiveData<Boolean> getWrapped() {
            return wrapped;
    }

    public MutableLiveData<Boolean> getSent() {
        return sent;
    }

    public LiveData<List<JobWrapper>> getWrapperListLive() {
        return this.wrapperListLive;
    }
}
