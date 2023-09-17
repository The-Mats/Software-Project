package com.example.android_navinside.ui.sync;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.android_navinside.network.interaction.JobInserter;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.job.JobRepository;

import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;

public class SyncJobs {


    //TODO gucken ob inject so geht
    @Inject
    JobInserter jobInserter;
    @Inject
    JobRepository jobRepository;

    List<JobWrapper> wrappers;

    MutableLiveData<Boolean> wrapped = new MutableLiveData<Boolean>();

    @SuppressLint("CheckResult")
    public void syncOnClick() {

        jobRepository.findAllJobsThatNeedsSyncFromDatabase().
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(jobIdList -> {
                    for (Long id : jobIdList) {
                        wrappers.add(jobInserter.getJobWrapperForJobId(id));
                    }
                    wrapped.setValue(true);
                }).
                subscribeOn(Schedulers.io()).
                subscribe(jobIdList -> Log.d("SyncJobs", "Jobliste aus DB geladen"),
                        throwable -> Log.e("SyncJobs","Jobliste nicht aus DB geladen"));

    }

    private Call<List<JobWrapper>> sendData() {
        wrapped.setValue(false);
        return jobRepository.updateJobs(wrappers);
    }
}
