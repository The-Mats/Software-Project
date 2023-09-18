package com.example.android_navinside.ui.sync;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.android_navinside.model.Job;
import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.job.JobService;
import com.example.android_navinside.persistence.MobileDatabase;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;

public class SyncJob {


    //TODO gucken ob inject so geht

    JobInserter jobInserter;

    JobRepository jobRepository;

    private JobWrapper wrapper;

    private Long jobId;

    private MutableLiveData<Boolean> wrapped = new MutableLiveData<Boolean>();

    private MutableLiveData<JobWrapper> wrapperLive = new MutableLiveData<JobWrapper>();


    @Inject
    public SyncJob(JobRepository jobRepository, MobileDatabase mobileDatabase) {
        this.jobRepository = jobRepository;
        jobInserter = new JobInserter(mobileDatabase);
    }


    @SuppressLint("CheckResult")
    public void syncOnClick(Long jobId) {

        this.jobId = jobId;

/*         ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(()-> {
            wrapper = jobInserter.getJobWrapperForJobId(jobId);
            Log.d("Sync", wrapper.getJob().getId().toString());
        });
        executor.shutdown(); */

        // wrapperLive.setValue(jobInserter.getJobWrapperForJobId(jobId));
        jobInserter.getJobWrapperForJobIdAsObs(jobId).observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(wrapper -> this.wrapped.setValue(true)).
                subscribeOn(Schedulers.io()).
                subscribe((edge) -> Log.d("NavViewModel", "Retrieved edge from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve edge from database.", throwable));

    }

    private Call<JobWrapper> sendData() {
        wrapped.setValue(false);
        return jobRepository.updateJob(jobId, wrapper);
    }

    public MutableLiveData<Boolean> getWrapped() {
        return wrapped;
    }

    public JobWrapper getWrapper() {
        return wrapper;
    }

    public MutableLiveData<JobWrapper> getWrapperLive() {
        return wrapperLive;
    }
}
