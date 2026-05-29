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
import com.example.android_navinside.ui.sync.SyncJob;
import com.example.android_navinside.ui.sync.SyncJobs;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

//import Job when rdy

@HiltViewModel
public class HomeViewModel extends ViewModel {

    private JobRepository jobRepository;

    private SyncJobs syncJobs;
    private EncPrefManager encPrefManager;

    private MutableLiveData<List<JobWrapper>> jobWrapperList = new MutableLiveData<List<JobWrapper>>();

    private MutableLiveData<JobData> currentJobData = new MutableLiveData<JobData>();

    private SyncJob syncJob;

    private MutableLiveData<ArrayList<JobData>> jobDataList = new MutableLiveData<ArrayList<JobData>>();

    @Inject
    public HomeViewModel(JobRepository jobRepository, SyncJobs syncJobs, EncPrefManager encPrefManager, SyncJob syncJob) {
        this.jobRepository = jobRepository;
        this.syncJobs = syncJobs;
        this.syncJob = syncJob;
        this.encPrefManager = encPrefManager;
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

    public void setCurrentJobData(JobData jobData) {
        Log.d("JobDataTest", jobData.getName());
        currentJobData.setValue(jobData);
    }
    
    public void sync() {
        List<JobWrapper> syncList = new ArrayList<JobWrapper>();
        if(jobWrapperList.getValue() == null) {
            jobWrapperList.setValue(new ArrayList<JobWrapper>());

        }
        syncJobs.syncOnClick();
    }
    
    public SyncJobs getSyncJobs() {
        return syncJobs;
    }
    public MutableLiveData<List<JobWrapper>> getJobWrapperList() {
        return this.jobWrapperList;
    }
    public MutableLiveData<JobData> getCurrentJobData() {
        return currentJobData;
    }
    public MutableLiveData<ArrayList<JobData>> getJobDataList() {
        return jobDataList;
    }
    public SyncJob getSyncJob() {return this.syncJob;}
    public String getName() { return encPrefManager.getName(); }
}

