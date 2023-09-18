package com.example.android_navinside.ui.home;

import com.example.android_navinside.network.interaction.JobWrapper;

public class ObjectData {
    private String name;
    private String description;
    private JobWrapper jobWrapper;



    public String getName() {
        return name;
    }

    public String getDescription() {

        return description;
    }
    public JobWrapper getJobWrapper() {
        return jobWrapper;
    }
    public void setDescription(String description) {

        this.description = description;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setJobWrapper(JobWrapper jobWrapper) {

        this.jobWrapper = jobWrapper;
    }

}
