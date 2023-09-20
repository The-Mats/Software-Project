package com.example.android_navinside.ui.capture;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Image;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;
import com.example.android_navinside.model.Location;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.schedulers.Schedulers;

@HiltViewModel
public class CaptureViewModel extends ViewModel {
    public final String CaptureViewModelTAG = "CaptureViewModelTAG";
    public final NodeRepository nodeRepository;
    public final JobRepository jobRepository;


    private byte[] image;
    private MutableLiveData<String> objName = new MutableLiveData<>();
    private MutableLiveData<Integer> qrUrl = new MutableLiveData<>();
    public MutableLiveData<List<Node>> waypointItems = new MutableLiveData<List<Node>>();
    public MutableLiveData<List<Node>> maintenanceObjItems = new MutableLiveData<List<Node>>();
    public MutableLiveData<List<Edge>> edgeItems = new MutableLiveData<List<Edge>>();
    private MutableLiveData<Node> currentNode = new MutableLiveData<Node>();
    private MutableLiveData<Edge> currentEdge= new MutableLiveData<Edge>();
    private MutableLiveData<String> description = new MutableLiveData<>();
    //@todo Use bundle to get taskId without hardcoding
    private Long taskId = 1L;

    public byte[] getImage(){
        return image;
    }
    public void setImage(byte[] image) {
        this.image = image;
        Log.d("CaptureViewModelTAG","image has been set" + image);
                Log.d("CaptureViewModelTAG",Byte.toString(image[3]) );
                Log.d("CaptureViewModelTAG", image.toString() );
    }

    public MutableLiveData<Task> currentTask = new MutableLiveData<Task>();

    private Long jobId;

    private MutableLiveData<Integer> spinnerSelectWaypointSelection = new MutableLiveData<>();

    // Getter methods for LiveData
    public LiveData<String> getDescriptionLiveData() {
        return description;
    }
    public LiveData<String> getObjNameLiveData() {
        return objName;
    }
    public LiveData<Integer> getQrUrlLiveData() {
        return qrUrl;
    }
    public LiveData<List<Node>> waypointItems() {
        return waypointItems;
    }
    public LiveData<Node> currentNode(){
        return currentNode;
    }
    public LiveData<Integer> getSpinnerSelectWaypointSelectionLiveData() {
        return spinnerSelectWaypointSelection;
    }

    private boolean spinnerPositionNeedsChange = false;


    // Setter methods to update LiveData
    public void setDescription(String description) {
        this.description.setValue(description);
    }
    public void setObjName(String objName) {
        this.objName.setValue(objName);
    }
    public void setQrUrl(Integer qrUrl) {
        this.qrUrl.setValue(qrUrl);
    }

    public boolean getSpinnerPositionNeedsChange() {
        return spinnerPositionNeedsChange;
    }

    public void setSpinnerPositionNeedsChange(boolean spinnerPositionNeedsChange) {
            this.spinnerPositionNeedsChange = spinnerPositionNeedsChange;
    }
    
    @Inject
    public CaptureViewModel(NodeRepository nodeRepository, JobRepository jobRepository){
        this.nodeRepository = nodeRepository;
        this.jobRepository = jobRepository;

    }

    @SuppressLint("CheckResult")
    public void getTask(){
        jobRepository.findOneTaskByIdFromDatabase(taskId)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(currentTask::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Task request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Task request not successful",throwable));
    }

    public void setSpinnerSelectWaypointSelection(int selection) {
        this.spinnerSelectWaypointSelection.setValue(selection);
    }
    public void setWaypointItems(List waypointItems){
        this.waypointItems.setValue(waypointItems);
    }
    //@todo inplement taskId instead of hardcode
    @SuppressLint("CheckResult")
    public void updateNodeDescription(String description) {
        currentNode.getValue().setDescription(description);

        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), 1L)
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                () -> {
                                    // Update successful
                                    Log.d(CaptureViewModelTAG, "Node descr update successful");
                                },
                                throwable -> {
                                    // Handle the error
                                    Log.e(CaptureViewModelTAG, "Node descr update failed", throwable);
                                }
                        );
        }
    @SuppressLint("CheckResult")
        public void updateNodeName(String name) {
        currentNode.getValue().setName(name);
        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), 1L)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Node name update successful");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Node name update failed", throwable);
                        }
                );
    }

    @SuppressLint("CheckResult")
    public void updateNodeImage(byte[] byteArray) {
        Image image = new Image(byteArray);

        image.setId(currentNode.getValue().getImageId());
        Log.d("CaptureViewModelTAG","imageUpade has been reached" + byteArray);
        currentNode.getValue().setImageId(null);
        nodeRepository.insertImageInDatabase(image)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        id -> {
                            Log.d(CaptureViewModelTAG, "The id is: " +id);
                            // Update successful
                            currentNode.getValue().setImageId(id);
                            nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), 1L)
                                    .subscribeOn(Schedulers.io())
                                    .observeOn(AndroidSchedulers.mainThread())
                                    .subscribe(
                                            () -> {
                                                // Update successful
                                                Log.d(CaptureViewModelTAG, "Node image update successful");
                                            },
                                            throwable -> {
                                                // Handle the error
                                                Log.e(CaptureViewModelTAG, "Node image update failed", throwable);
                                            }
                                    );
                            Log.d(CaptureViewModelTAG, "Node image update successful " + id + currentNode.getValue().getImageId());
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Node image update failed", throwable);
                        }
                );
    }
    @SuppressLint("CheckResult")
    public void updateNodeQrCode(String qrURL) {
        currentNode.getValue().setQrURL(qrURL);
        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), 1L)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Node qrURL update successful"+qrURL+"Test");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Node qrURL update failed", throwable);
                        }
                );
    }
    @SuppressLint("CheckResult")
    public void updateEdgeDescription(String description) {
        currentEdge.getValue().setDescription(description);

       jobRepository.updateEdgeInDatabase(currentEdge.getValue())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Edge description update successful");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Edge description update failed", throwable);
                        }
                );
    }
    @SuppressLint("CheckResult")
    public void updateEdgeImage(String description) {
        currentEdge.getValue().setDescription(description);

        jobRepository.updateEdgeInDatabase(currentEdge.getValue())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Edge description update successful");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Edge description update failed", throwable);
                        }
                );
    }

   /* @SuppressLint("CheckResult")
    public void updateEdgeToNodeId(String description) {
        currentEdge.getValue().setDescription(description);

        jobRepository.updateEdgeInDatabase(currentEdge.getValue())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Edge description update successful");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Edge description update failed", throwable);
                        }
                );
    }
    @SuppressLint("CheckResult")
    public void updateEdgeFromNodeId(String description) {
        currentEdge.getValue().setDescription(description);

        jobRepository.updateEdgeInDatabase(currentEdge.getValue())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        () -> {
                            // Update successful
                            Log.d(CaptureViewModelTAG, "Edge description update successful");
                        },
                        throwable -> {
                            // Handle the error
                            Log.e(CaptureViewModelTAG, "Edge description update failed", throwable);
                        }
                );
    }*/
    @SuppressLint("CheckResult")
    public void requestAllWaypoints(){
        nodeRepository.findAllNodesByTaskIdFromDatabase(taskId)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(waypointItems::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Node List request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Node List request not successful",throwable));
    }
    @SuppressLint("CheckResult")
    public void requestAllMaintenanceObj(){
        nodeRepository.findAllNodesByTaskIdFromDatabase(taskId)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(maintenanceObjItems::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Node List request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Node List request not successful",throwable));
    }
    @SuppressLint("CheckResult")
    public void requestAllEdges(){
        jobRepository.findAllEdgesByTaskIdFromDatabase(taskId)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(edgeItems::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Node List request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Node List request not successful",throwable));
    }
    @SuppressLint("CheckResult")
    public void setCurrentNode(Node node){
        currentNode.setValue(node);
    }


    @SuppressLint("CheckResult")
    public void setCurrentEdge(Edge edge){
        currentEdge.setValue(edge);
    }

    public void onSpinnerItemSelected(int spinnerId, String selectedItem) {

         if ("Wegpunkt".equals(selectedItem)) {

        } else if ("Wartungsobjekt".equals(selectedItem)) {

        } else if ("Weg".equals(selectedItem)) {

        }

        if ("placeholderforicon".equals(selectedItem)){
        } else if ("placeholder".equals(selectedItem)){

        }

    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    // TODO: Implement the ViewModel
}