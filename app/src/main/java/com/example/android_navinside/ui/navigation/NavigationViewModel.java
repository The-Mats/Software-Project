package com.example.android_navinside.ui.navigation;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.model.Job;

import android.graphics.BitmapFactory;
import android.util.Log;

import org.junit.Assert;

import java.util.Date;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    //-----------------DB-Zugriff-------------------------------------------------------------------
    private JobRepository jobRepository;
    private NodeRepository nodeRepository;
    private StepWrapper stepWrapper;

    //------------------Objekte---------------------------------------------------------------------

    private MutableLiveData<Task> currentTaskObj = new MutableLiveData<Task>();
    private MutableLiveData<Job> currentJobObj = new MutableLiveData<Job>();
    private Edge edgeAsCurrent;
    private Node nodeAsCurrent;
    private Edge prevEdge;
    private Edge nextEdge;


    //------------------CurrentAsLong---------------------------------------------------------------
    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    //------------------Flags-----------------------------------------------------------------------
    //true if currentStep is a node, false for edge
    private boolean nodeFlag;
    private long startFlag;
    private long endFlag;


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
        if (nodeFlag) {
            if(nodeAsCurrent.getMaintenanceObject()) {
                return "Maintenance";
            } else {
                return "Waypoint";
            }
        } else {
            return "Edge";
        }
    }

    public Job getCurrentJobObj() { return this.currentJobObj.getValue();}


    //------------------StateInit-------------------------------------------------------------------
   @SuppressLint("CheckResult")
    public void setStartStep() {
       //jobRepository.findJobByIdFromDatabase(currentJob.getValue())
       //        .observeOn(AndroidSchedulers.mainThread())
       //        .doAfterSuccess(job -> setStartonSuccess(job))
       //        .subscribeOn(Schedulers.io())
       //        .subscribe((Job) -> Log.d("NavViewModel", "Retrieved job from database."),
       //                                throwable -> Log.e("NavViewModel", "Could not retrieve job from database.", throwable));
       //nodeFlag = true;
       //Log.d("NvViewModel", currentJobObj.getTaskId().toString());
       //stepWrapper.setJob(job);
       //stepWrapper.setTask(job.getTaskId());
       //currentStep.setValue(stepWrapper.provideNodeId());
    }

    @SuppressLint("CheckResult")
    public void setCurrentJobObj (Long id) {
        jobRepository.findJobByIdFromDatabase(id)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(currentJobObj::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Job) -> Log.d("NavViewModel", "Retrieved job from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve job from database.", throwable));

    }

    @SuppressLint("CheckResult")
    public void setCurrentTaskObj () {
        jobRepository.findOneTaskByIdFromDatabase(current)
    }

    public Single<Task> getTaskFromDB(Long id) {
        return jobRepository.findOneTaskByIdFromDatabase(
    }

    public Single<Node> getStartNode(Long id) {
        return
    }



    @SuppressLint("CheckResult")
    public void initWithJobId(Long Id) {

        nodeRepository.findOneNodeByIdFromDatabase(getStartNode(1l).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(node -> {nodeAsCurrent = node;
                                        currentStep = node.getId();}
                                        ).
                subscribeOn(Schedulers.io()).
                subscribe((Job) -> Log.d("NavViewModel", "Retrieved job from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve job from database.", throwable));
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
        if(nodeFlag) {
            byte [] image = nodeAsCurrent.getImage();
            return BitmapFactory.decodeByteArray(image, 0, image.length);
        } else {
            byte [] image = edgeAsCurrent.getImage();
            return BitmapFactory.decodeByteArray(image, 0, image.length);
        }
    }

    public String getDescription() {
        if(nodeFlag) {
            return nodeAsCurrent.getDescription();
        } else {
            return edgeAsCurrent.getDescription();
        }
    }

    public String getName() {
        return nodeAsCurrent.getName();
    }
    public String getTaskName() {
        return currentTaskObj.getValue().getName();
    }

/*     public void setMaintenanceObjectDate() {
            Date date    = new Date();
            this.nodeAsCurrent.setLastCompleted(date);
            nodeRepository.UpdateNodeInDatabase(nodeAsCurrent, currentTaskObj.getId()).
                subscribeOn(Schedulers.io()).
                subscribe();

            JobLog jobLog = jobRepository.findOneJobLogByMaintenanceObjectIdAndJobIdFromDatabase(nodeAsCurrent.getId(), currentJobObj.getId()).blockingGet();
            jobLog.setCompleted(date);
            jobRepository.updateJobLogInDatabase(jobLog).
                    subscribeOn(Schedulers.io()).
                    subscribe();

    } */


    public void setJobCompleted() {
        Date date    = new Date();
        Job job      = new Job();
        currentJobObj.setValue(job);
        currentJobObj.
        jobRepository.updateJobInDatabase(currentJobObj.getValue()).
               observeOn(AndroidSchedulers.mainThread()).
               subscribeOn(Schedulers.io()).
               subscribe(() -> Log.d("NavViewModel", "Retrieved job from database."),
                                       throwable -> Log.e("NavViewModel", "Could not retrieve job from database.", throwable));
        currentTaskObj.setLastComplete(date);
        jobRepository.updateTaskInDatabase(this.currentTaskObj).
                subscribeOn(Schedulers.io()).
                subscribe();
    }

    // TODO insert für current (dadurch wird job modified)
}