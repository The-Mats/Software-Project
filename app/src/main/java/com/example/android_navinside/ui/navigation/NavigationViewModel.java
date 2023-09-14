package com.example.android_navinside.ui.navigation;

import android.graphics.Bitmap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.maintenanceObject.MaintenanceObjectRepository;
import com.example.android_navinside.network.waypoint.WaypointRepository;
import android.graphics.BitmapFactory;
import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    private JobRepository jobRepository;
    private MaintenanceObjectRepository maintenanceObjectRepository;
    private WaypointRepository waypointRepository;

    private MutableLiveData<Long> currentJob = new MutableLiveData<Long>();

    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    private long previousStep;

    private long nextStep;

    //true if currentStep is a node, false for edge
    private boolean nodeFlag = true;


    @Inject
    NavigationViewModel(JobRepository jobRepository,
                        MaintenanceObjectRepository maintenanceObjectRepository,
                        WaypointRepository waypointRepository) {
        this.jobRepository = jobRepository;
        this.maintenanceObjectRepository = maintenanceObjectRepository;
        this.waypointRepository = waypointRepository;
    }

    public void setCurrentJob(Long jobId) { this.currentJob.setValue(jobId); }

    public LiveData<Long> getCurrentJob() { return currentJob; }

    public void setCurrentStep(Long currentLocationId) { this.currentStep.setValue(currentLocationId); }

    public LiveData<Long> getCurrentStep() { return currentStep; }


    public boolean getNodeFlag() { return nodeFlag; }

    public boolean currentIsWaypoint() {
        // TODO DB Anfrage mit Currentstep
        return true;
    }

    public void setStartStep() {
        // TODO DB Anfrage an Start und in current packen
    }



    //TODO nullpointer bei start und Endpunkt vermeiden!!!
    public void nextStep() {
        if (nodeFlag) {
            previousStep = currentStep.getValue();
            long nextCurrentStep = nextStep;
            // nextStep   = TODO DB Anfrage Endpunkt der nextStep Edge;
            nodeFlag = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        } else {
            previousStep = currentStep.getValue();
            long nextCurrentStep = nextStep;
            // nextStep   = TODO DB Anfrage Endpunkt der currentStep Edge;
            nodeFlag = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        }
    }

    public void previousStep() {
        if (nodeFlag) {
            nextStep = currentStep.getValue();
            long nextCurrentStep = previousStep;
            // previousStep   = TODO DB Anfrage Startpunkt der previousStep Edge;
            nodeFlag = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        } else {
            nextStep = currentStep.getValue();
            long nextCurrentStep = previousStep;
            // previousStep   = TODO DB Anfrage Startpunkt der currentStep Edge;
            nodeFlag = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        }
    }

    public Bitmap getPicture() {

        // TODO Eigentlich hier eine DB Anfrage
        byte[] image = new byte[0];
        return BitmapFactory.decodeByteArray(image, 0, image.length, null);
    }

    public String getDescription() {

        // TODO Eigentlich hier eine DB Anfrage

        return "Hallo";
    }

    public String getName() {

        // TODO Eigentlich hier eine DB Anfrage

        return "Hallo";
    }


    // TODO insert für current (dadurch wird job modified)
}