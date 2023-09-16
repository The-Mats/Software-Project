package com.example.android_navinside.ui.navigation;

import android.annotation.SuppressLint;
import android.util.Log;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;


import java.util.Date;
import java.sql.Timestamp;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import kotlin.Triple;


public class StepWrapper {

    private Task task;
    private Job job;
    private Edge edgeAsCurrent;
    private Node nodeAsCurrent;
    private Edge prevEdge;
    private Edge nextEdge;
    boolean isNode;
    private JobRepository jobRepository;
    private NodeRepository nodeRepository;

    @Inject
    public StepWrapper(JobRepository jobRepository, NodeRepository nodeRepository) {
        this.jobRepository = jobRepository;
        this.nodeRepository = nodeRepository;
    }

    @SuppressLint("CheckResult")
    public void setTask(Long taskId) {

            //this.task = jobRepository.findOneTaskByIdFromDatabase(taskId).blockingGet();
            //this.nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(task.getFirstNodeId()).blockingGet();
            //Log.d("StepWrapper", "hier komm ich hin");
            //this.isNode = true;
            //// TODO Find ONE Edge By FromNodeID and taskId
            //this.nextEdge = jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();

        jobRepository.findOneTaskByIdFromDatabase(taskId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(task -> {this.task = task;
                                        nodeRepository.findOneNodeByIdFromDatabase(task.getId()).
                                                observeOn(AndroidSchedulers.mainThread()).
                                                doAfterSuccess(node -> {this.nodeAsCurrent = node;
                                                                        this.isNode = true;
                                                                        jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).
                                                                                observeOn(AndroidSchedulers.mainThread()).
                                                                                doAfterSuccess((edge) -> this.nextEdge = edge).
                                                                                subscribeOn(Schedulers.io()).
                                                                                subscribe((edge) -> Log.d("StepWrapper", "Next Edge in setTask found"),
                                                                                        throwable -> Log.e("StepWrapper", "Next Edge in setTask not found", throwable));
                                             }).subscribeOn(Schedulers.io()).
                                                subscribe((node) -> Log.d("StepWrapper", "Current Node in setTask found"),
                                                        throwable -> Log.e("StepWrapper", "Current Node in setTask not found", throwable));
             }).subscribeOn(Schedulers.io()).
                subscribe((task) -> Log.d("StepWrapper", "Task in setTask found"),
                        throwable -> Log.e("StepWrapper", "Task in setTask not found", throwable));
    }



    public Long nextStep() {
        if (isNode) {
            edgeAsCurrent = nextEdge;
            isNode        = !isNode;
            return edgeAsCurrent.getId();
        } else {
            nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(edgeAsCurrent.getToNodeId()).blockingGet();
            prevEdge      = edgeAsCurrent;
            nextEdge      = jobRepository.findEdgeByFromNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();
            isNode        = !isNode;
            return nodeAsCurrent.getId();
        }
    }
    public Long previousStep() {
        if (isNode) {
            edgeAsCurrent = prevEdge;
            isNode        = !isNode;
            return edgeAsCurrent.getId();
        } else {
            nodeAsCurrent = nodeRepository.findOneNodeByIdFromDatabase(edgeAsCurrent.getFromNodeId()).blockingGet();
            prevEdge      = jobRepository.findEdgeByToNodeIdFromDatabase(this.nodeAsCurrent.getId(), this.task.getId()).blockingGet();
            nextEdge      = edgeAsCurrent;
            isNode        = !isNode;
            return nodeAsCurrent.getId();
        }
    }







}
