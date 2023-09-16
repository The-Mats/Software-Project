package com.example.android_navinside.ui.navigation;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.persistence.MobileDatabase;

import android.graphics.BitmapFactory;
import android.util.Log;

import org.junit.Assert;

import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    private JobRepository jobRepository;
    private NodeRepository nodeRepository;
    private StepWrapper stepWrapper;
    private MutableLiveData<Job> currentJobObj = new MutableLiveData<Job>();

    private MutableLiveData<Long> currentJob = new MutableLiveData<Long>();

    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    //true if currentStep is a node, false for edge
    private boolean nodeFlag;

    private JobLog joblog;
    private JobLog joblogg;


    @Inject
    NavigationViewModel(JobRepository jobRepository,
                        NodeRepository nodeRepository,
                        MobileDatabase mobileDatabase,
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
        return stepWrapper.provideCurrentType();
    }

    public LiveData<Job> getCurrentJobObj() { return this.currentJobObj;}
    
   @SuppressLint("CheckResult")
    public void setStartStep() {
        //this.currentJobObj = jobRepository.findJobByIdFromDatabase(currentJob.getValue()).blockingGet();

/*        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(()-> {

                //joblog = new JobLog(2L, new Date(), 2L, 2L);
                //jobRepository.insertJobLogIntoDatabase(joblog).subscribeOn(Schedulers.io())
                //    .subscribe(() -> Log.d("TAG", "Updated database."),
                //            throwable -> Log.e("TAG", "Could not update database.", throwable));
                //joblogg = jobRepository.findOneJobLogByIdFromDatabase(2L).blockingGet();

                    //currentJobObj = jobRepository.findJobByIdFromDatabase(1L).blockingGet();
                    //Log.d("NvViewModel", currentJobObj.getTaskId().toString());


                        //.subscribe(() -> currentJobObj = job),
                        //        throwable -> Log.e("DB Zugriff von NavViewModel", "Could not retrieve job from database."));

                //Log.d("NvViewModel", currentJobObj.getTaskId().toString());
                //currentJob.setValue(1L);
                //stepWrapper.setTask(currentJobObj.getTaskId());
                //stepWrapper.setJob(currentJobObj.getId());

        });
        executor.shutdown();*/
       jobRepository.findJobByIdFromDatabase(1L)
               .observeOn(AndroidSchedulers.mainThread())
               .doAfterSuccess(currentJobObj::postValue)
               .subscribeOn(Schedulers.io())
               .subscribe((Job) -> Log.d("NavViewModel", "Retrieved books from database."),
                                       throwable -> Log.e("NavViewModel", "Could not retrieve books from database.", throwable));
       //currentStep.setValue(stepWrapper.provideNodeId());
       nodeFlag = true;
    }

    public void setStartonSuccess() {
           // stepWrapper.setTask(currentJobObj.getTaskId());
        //stepWrapper.setJob(currentJobObj.getId());
    }

    //TODO nullpointer bei start und Endpunkt vermeiden!!!
    public void nextStep() {
        nodeFlag = !nodeFlag;
        currentStep.setValue(stepWrapper.nextStep());
        currentStep.setValue((long)2);
    }

    public void previousStep() {
        nodeFlag = !nodeFlag;
        currentStep.setValue(stepWrapper.previousStep());

    }

    public Bitmap getPicture() {
            byte [] image = stepWrapper.providePicture();
            return BitmapFactory.decodeByteArray(image, 0, image.length);
    }

    public String getDescription() { return stepWrapper.provideDescription(); }

    public String getName() {
        return stepWrapper.provideName();
    }
    public String getTaskName() {
        return stepWrapper.provideTaskName();
    }


    public void setMaintenanceConfirmed() {
        stepWrapper.setMaintenanceObjectDate();
    }

    public void setJobCompleted() {
        stepWrapper.setJobCompleted();
    }


    // TODO insert für current (dadurch wird job modified)
}