package com.example.android_navinside.ui.home;
//For Testing Only delete this page when not needed anymore!!

import com.example.android_navinside.network.interaction.JobWrapper;

import java.io.Serializable;

public class JobData implements Serializable {

    private String Name;
    private int Objectamount;
    private JobWrapper jobWrapper;

    public void setName(String name) {
        this.Name = name;
    }

    public void setObjectamount(int objectamount) {
        this.Objectamount = objectamount;
    }

    public void setJobWrapper(JobWrapper jobWrapper) {
        this.jobWrapper = jobWrapper;
    }

    public String getName() {
        return Name;
    }

    public int getObjectamount() {
        return Objectamount;
    }

    public JobWrapper getJobWrapper() {
        return jobWrapper;
    }

  
}
