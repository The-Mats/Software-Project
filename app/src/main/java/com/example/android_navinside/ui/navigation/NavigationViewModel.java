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

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    //-----------------DB-Zugriff-------------------------------------------------------------------
    private JobRepository jobRepository;
    private NodeRepository nodeRepository;

    //------------------Objekte---------------------------------------------------------------------

    private Task currentTaskObj;
    private Job currentJobObj;
    private Edge edgeAsCurrent;
    private Node nodeAsCurrent;
    
    private Long jobId;
    private MutableLiveData<Edge> prevEdge = new MutableLiveData<Edge>();
    private MutableLiveData<Edge> nextEdge = new MutableLiveData<Edge>();


    //------------------CurrentAsLong---------------------------------------------------------------
    private MutableLiveData<Long> currentStep = new MutableLiveData<Long>();

    //------------------Flags-----------------------------------------------------------------------
    //true if currentStep is a node, false for edge
    private boolean nodeFlag;
    private long startFlag;
    private long endFlag;
    private JobLog currentJobLog;


    @Inject
    NavigationViewModel(JobRepository jobRepository,
                        NodeRepository nodeRepository) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;

    }
    public LiveData<Edge> getPrevEdge() {
        return prevEdge;
    }

    public LiveData<Edge> getNextEdge() {
        return nextEdge;
    }
    
    public void setJobId(Long jobId) { this.jobId = jobId; }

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

    public Job getCurrentJobObj() { return this.currentJobObj;}


    //------------------StateInit-------------------------------------------------------------------

    @SuppressLint("CheckResult")
    public void initCurrentStepWithJobId(Long jobId) {
        prevEdge.setValue(null);
        nextEdge.setValue(null);
        jobRepository.findJobByIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(job -> this.currentJobObj = job).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));

        prevEdge.setValue(null);
        nodeRepository.findStartNodeByJobIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(node -> {nodeAsCurrent = node;
                                        nodeFlag = true;
                                        currentStep.setValue(node.getId());}
                ).
                subscribeOn(Schedulers.io()).
                subscribe((node) -> Log.d("NavViewModel", "Retrieved node from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve node from database.", throwable));

        jobRepository.findStartEdgeByJobIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(edge -> nextEdge.setValue(edge)).
                subscribeOn(Schedulers.io()).
                subscribe((edge) -> Log.d("NavViewModel", "Retrieved edge from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve edge from database.", throwable));

        jobRepository.findOneTaskByJobIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(task -> currentTaskObj = task).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));
    }

    @SuppressLint("CheckResult")
    public void previousStep() {
        if (nodeFlag) {
            edgeAsCurrent = prevEdge.getValue();
            nodeFlag      = !nodeFlag;
            prevEdge.setValue(null);
            nextEdge.setValue(null);
            currentStep.setValue(edgeAsCurrent.getId());
        } else {
            nextEdge.setValue(edgeAsCurrent);
            Long id  = edgeAsCurrent.getFromNodeId();
            nodeRepository.findOneNodeByIdFromDatabase(id).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(node -> {nodeAsCurrent = node;
                                        nodeFlag = !nodeFlag;
                                        currentStep.setValue(nodeAsCurrent.getId());}).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));

            jobRepository.findEdgeByToNodeIdFromDatabase(id, currentTaskObj.getId()).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(edge -> {prevEdge.setValue(edge);
                                        currentStep.setValue(currentStep.getValue());}).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));
        }
    }

    @SuppressLint("CheckResult")
    public void nextStep() {
        if (nodeFlag) {
            edgeAsCurrent = nextEdge.getValue();
            nodeFlag      = !nodeFlag;
            prevEdge.setValue(null);
            nextEdge.setValue(null);
            currentStep.setValue(edgeAsCurrent.getId());

        } else {
            prevEdge.setValue(edgeAsCurrent);
            Long id       = edgeAsCurrent.getToNodeId();
            nodeRepository.findOneNodeByIdFromDatabase(id).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(node -> {nodeAsCurrent = node;
                                        nodeFlag = !nodeFlag;
                                        currentStep.setValue(id);}).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));

            jobRepository.findEdgeByFromNodeIdFromDatabase(id, currentTaskObj.getId()).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(edge -> {nextEdge.setValue(edge);
                                        currentStep.setValue(currentStep.getValue());}).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));

            Log.d("NavViewModel", currentStep.getValue().toString());
        }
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
        return currentTaskObj.getName();
    }

    public void setMaintenanceObjectDate() {
        Date date    = Calendar.getInstance().getTime();
        this.nodeAsCurrent.setLastCompleted(date);
        nodeRepository.UpdateNodeInDatabase(nodeAsCurrent, currentTaskObj.getId()).
                subscribeOn(Schedulers.io()).
                subscribe();

        jobRepository.findOneJobLogByMaintenanceObjectIdAndJobIdFromDatabase(nodeAsCurrent.getId(), jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(jobLog -> {
                    this.currentJobLog = jobLog;
                    this.currentJobLog.setCompleted(date);
                    jobRepository.updateJobLogInDatabase(currentJobLog).
                            subscribeOn(Schedulers.io()).
                            subscribe();
                }).
                subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("NavViewModel", "Retrieved task from database."),
                        throwable -> Log.e("NavViewModel", "Could not retrieve task from database.", throwable));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
        //Log.d("Datum", dateFormat.format(date));

        if(nextEdge.getValue() == null) {
            setJobCompleted();
        }

    }


    @SuppressLint("CheckResult")
    public void setJobCompleted() {
        Date date    = Calendar.getInstance().getTime();
        currentJobObj.setCompleted(date);
        jobRepository.updateJobInDatabase(this.currentJobObj).
                observeOn(AndroidSchedulers.mainThread()).
                subscribeOn(Schedulers.io()).
                subscribe();

        currentTaskObj.setLastComplete(date);
        jobRepository.updateTaskInDatabase(this.currentTaskObj).
                observeOn(AndroidSchedulers.mainThread()).
                subscribeOn(Schedulers.io()).
                subscribe();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
        Log.d("Datum", dateFormat.format(currentTaskObj.getLastComplete()));
    }

    // TODO insert für current (dadurch wird job modified)
}