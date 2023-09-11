package com.example.android_navinside.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import com.example.android_navinside.model.*;
//import Job when rdy

public class HomeViewModel extends ViewModel {
    private MutableLiveData<List<Job>> jobs = new MutableLiveData();

    public MutableLiveData<List<Job>> getJobs() {
        return jobs;
    }

    public void synchronizeAllJobs() {
        //TODO: synchronize jobs here
    }
    }