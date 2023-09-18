package com.example.android_navinside.ui.home;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import com.example.android_navinside.model.*;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.network.job.JobRepository;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

//import Job when rdy

@HiltViewModel
public class HomeViewModel extends ViewModel {
    private MutableLiveData<List<Job>> jobs = new MutableLiveData();
    private JobRepository jobRepository;


    private final String TAG = "NavIns";

    private MutableLiveData<List<JobWrapper>> jobWrapperList = new MutableLiveData<List<JobWrapper>>();



    private MutableLiveData<JobData> currentJobData = new MutableLiveData<JobData>();

    public MutableLiveData<ArrayList<JobData>> getJobDataList() {
        return jobDataList;
    }

    public void setJobDataList(MutableLiveData<ArrayList<JobData>> jobDataList) {
        this.jobDataList = jobDataList;
    }

    private MutableLiveData<ArrayList<JobData>> jobDataList = new MutableLiveData<ArrayList<JobData>>();

    @Inject
    public HomeViewModel(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    //public LiveData<List<Job>> getJobs() {
    //    return jobs;
    //}

    public void synchronizeAllJobs() {
        //TODO: synchronize jobs here


/*
    jobRepository.getAllJobsFromDatabase().enqueue(new JobRepository.Callback() {
            //@Override
            public void onResponse(@NonNull Call<List<Job>> call, @NonNull Response<List<Job>> response) {
                assert response.body() != null;
                jobs.postValue(response.body()); // Update the LiveData with fetched dat
                }
            //@Override
            public void onFailure(@NonNull Call<Job> call, @NonNull Throwable t) {
                Log.e("NavIns", "Could not reach Backend.", t);
                }
        });
*/
    }


    public void loadAllJobsFromDb() {
        jobRepository.findAllJobsFromDatabase()
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(jobs::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((books) -> Log.d(TAG, "Retrieved jobs from database."),
                        throwable -> Log.e(TAG, "Could not retrieve jobs from database.", throwable));
    }
    public void setJobWrapperList(List<JobWrapper> jobWrapperList) {
        this.jobWrapperList.setValue(jobWrapperList);
    }

    public void createJobData(){
        ArrayList<JobData> joblist = new ArrayList();
        for (JobWrapper jobwrapper : jobWrapperList.getValue()) {
            JobData jobData = new JobData();
            String jobName = jobwrapper.getTask().getName();
            List<Node> nodes = jobwrapper.getNodes();
            int cnt = 0;
            for(Node node : nodes) {
                if(node.getMaintenanceObject()) {
                    cnt++;
                }
            }
            jobData.setJobWrapper(jobwrapper);
            jobData.setName(jobName);
            jobData.setObjectamount(cnt);
            joblist.add(jobData);

        }
        jobDataList.setValue(joblist);
    }

    public List<ObjectData> createObjectData(JobData jobData) {
        ArrayList<ObjectData> objectList = new ArrayList();
        List<Node> nodes = jobData.getJobWrapper().getNodes();
        
        for(Node node : nodes) {
            if(node.getMaintenanceObject()) {
                    ObjectData object = new ObjectData();
                    object.setDescription(node.getDescription());
                    object.setName(node.getName());
                    objectList.add(object);
            }
        } return objectList;
    }



    public MutableLiveData<List<JobWrapper>> getJobWrapperList() {
         return this.jobWrapperList;
    }
    public MutableLiveData<JobData> getCurrentJobData() {
        return currentJobData;
    }
    public void setCurrentJobData(JobData jobData) {
        Log.d("JobDataTest", jobData.getName());
        currentJobData.setValue(jobData);
    }

    
}

