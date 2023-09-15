package com.example.android_navinside.ui.navigation;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import android.graphics.BitmapFactory;
import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

// @HiltViewModel
public class NavigationViewModel extends ViewModel {

    private JobRepository jobRepository;
    private NodeRepository nodeRepository;

    private MutableLiveData<Long> currentJob = new MutableLiveData<Long>();

    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    private long previousStep;

    private long nextStep;

    //true if currentStep is a node, false for edge
    private boolean nodeFlag = true;


    @Inject
    NavigationViewModel(JobRepository jobRepository,
                        NodeRepository nodeRepository) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;

    }

    public void setCurrentJob(Long jobId) { this.currentJob.setValue(jobId); }

    public LiveData<Long> getCurrentJob() { return currentJob; }

    public void setCurrentStep(Long currentLocationId) { this.currentStep.setValue(currentLocationId); }

    public LiveData<Long> getCurrentStep() { return currentStep; }


    public boolean getNodeFlag() { return nodeFlag; }

    public boolean currentIsWaypoint() {
       return nodeRepository.isNodeWaypointFromDatabase(getCurrentStep().getValue());
    }
    
    @SuppressLint("CheckResult")
    public void setStartStep() {
        //jobRepository.findFirstNodeIdByJobIdFromDatabase(currentJob.getValue()).
        //    observeOn(AndroidSchedulers.mainThread()).
        //    doAfterSuccess(currentJob::postValue).
        //    subscribeOn(Schedulers.io());
        
        // TODO in current speichern
    }



    //TODO nullpointer bei start und Endpunkt vermeiden!!!
    public void nextStep() {
        if (nodeFlag) {
            previousStep         = currentStep.getValue();
            long nextCurrentStep = nextStep;
            // nextStep             = nodeRepository.findToNodeIdFromEdgeByIdFromDatabase(nextStep);
            nodeFlag             = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        } else {
            previousStep         = currentStep.getValue();
            long nextCurrentStep = nextStep;
            // nextStep             = nodeRepository.findToNodeIdFromEdgeByIdFromDatabase(currentStep.getValue());
            nodeFlag             = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        }
    }

    public void previousStep() {
        if (nodeFlag) {
            nextStep             = currentStep.getValue();
            long nextCurrentStep = previousStep;
            previousStep         = nodeRepository.findFromNodeIdFromEdgeByIdFromDatabase(previousStep);
            nodeFlag             = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        } else {
            nextStep             = currentStep.getValue();
            long nextCurrentStep = previousStep;
           previousStep         = nodeRepository.findFromNodeIdFromEdgeByIdFromDatabase(currentStep.getValue());
            nodeFlag             = !nodeFlag;
            currentStep.setValue(nextCurrentStep);
        }
    }

    public Bitmap getPicture() {
        if (nodeFlag) {
           byte[] image = nodeRepository.findImageFromNodeByIdFromDatabase(currentStep.getValue());
           return BitmapFactory.decodeByteArray(image, 0, image.length);
        } else {
           byte[] image = nodeRepository.findImageFromEdgeByIdFromDatabase(currentStep.getValue());
           return BitmapFactory.decodeByteArray(image, 0, image.length);
        }
    }

    public String getDescription() {
        if (nodeFlag) {
            return nodeRepository.findDescriptionFromNodeById(currentStep.getValue());
        } else {
            return nodeRepository.findDescriptionFromEdgeById(currentStep.getValue());
        }
    }

    public String getName() {
         return nodeRepository.findNameFromNodeById(currentStep.getValue());
    }


    // TODO insert für current (dadurch wird job modified)
}