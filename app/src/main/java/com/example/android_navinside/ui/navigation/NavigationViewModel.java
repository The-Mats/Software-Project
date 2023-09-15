package com.example.android_navinside.ui.navigation;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.model.Job;
import android.graphics.BitmapFactory;
import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    private JobRepository jobRepository;
    private NodeRepository nodeRepository;
    private StepWrapper stepWrapper;
    private Job currentJobObj;

    private MutableLiveData<Long> currentJob = new MutableLiveData<Long>();

    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    //true if currentStep is a node, false for edge
    private boolean nodeFlag;


    @Inject
    NavigationViewModel(JobRepository jobRepository,
                        NodeRepository nodeRepository,
                        StepWrapper stepWrapper) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;
        this.stepWrapper = stepWrapper;
    }

    public void setCurrentJob(Long jobId) { this.currentJob.setValue(jobId); }

    public LiveData<Long> getCurrentJob() { return currentJob; }

    public void setCurrentStep(Long currentLocationId) { this.currentStep.setValue(currentLocationId); }

    public LiveData<Long> getCurrentStep() { return currentStep; }

    public String getCurrentType() {
        return stepWrapper.getCurrentType();
    }
    
    @SuppressLint("CheckResult")
    public void setStartStep() {

        this.currentJobObj = jobRepository.findJobByIdFromDatabase(currentJob.getValue()).blockingGet();
        stepWrapper.setTask(currentJobObj.getTaskId());

        currentStep.setValue(stepWrapper.getNodeId());

        nodeFlag = true;
    }



    //TODO nullpointer bei start und Endpunkt vermeiden!!!
    public void nextStep() {
        nodeFlag = !nodeFlag;
        currentStep.setValue(stepWrapper.nextStep());
    }

    public void previousStep() {
        nodeFlag = !nodeFlag;
        currentStep.setValue(stepWrapper.previousStep());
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