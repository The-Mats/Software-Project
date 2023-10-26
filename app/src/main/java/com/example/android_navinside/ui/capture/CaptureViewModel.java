package com.example.android_navinside.ui.capture;

import android.annotation.SuppressLint;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Image;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

    private MutableLiveData<Long> newNodeId = new MutableLiveData<Long>();

    //@todo Use bundle to get taskId without hardcoding
    private Long taskId;

    private Long jobId;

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

    // Steht auf true, falls beim nächsten onCreateView ein Spinner State geladen werden soll
    private boolean spinnerPositionNeedsChange = false;
    // "Wayp", "Maint" oder "Edge", wird über Spinner gesettet
    private String currentType = "Wayp";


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
    public void setCurrentType(String newType) {
        this.currentType = newType;
    }
    public String getCurrentType() {
        return this.currentType;
    }

    public MutableLiveData<Long> getNewNodeId() {
        return newNodeId;
    }
    public void setNewNodeId(Long newNodeId) {
        this.newNodeId.setValue(newNodeId);
    }
    
    @Inject
    public CaptureViewModel(NodeRepository nodeRepository, JobRepository jobRepository){
        this.nodeRepository = nodeRepository;
        this.jobRepository = jobRepository;

    }

    // TODO !!!!!!!!!!!!!! Mats hinweise im Discord beachten (Unterscheidung Wayp Maint) !!!!!!!!

    @SuppressLint("CheckResult")
    public void deleteCurrentNode() {
        if (currentNode.getValue() == null) {
            Log.e("CapViewMod delNode", "Kann nicht gelöscht werden");

        } else  {
            // Aus/eingehende Kanten suchen und speichern
            Edge ausgehend = null;
            Edge eingehend = null;

            for (Edge edge : edgeItems.getValue()) {
                if (edge.getFromNodeId().equals(currentNode.getValue().getId())) {
                    ausgehend = edge;
                } else if (edge.getToNodeId().equals(currentNode.getValue().getId())){
                    eingehend = edge;
                }
            }
            Log.d("CapViewMod", currentTask.getValue().getFirstNodeId().toString());
            Log.d("CapViewMod", currentNode.getValue().getId().toString());

            //Start Node
            if (currentNode.getValue().getId().equals(currentTask.getValue().getFirstNodeId())) {

                if (ausgehend != null) {
                    currentTask.getValue().setFirstNodeId(ausgehend.getToNodeId());

                    Completable c1 = jobRepository.deleteNodeForTaskFromDatabase(taskId, currentNode.getValue().getId());

                    Completable c2 = jobRepository.updateTaskInDatabase(currentTask.getValue());

                    Completable c3 = jobRepository.deleteEdgeInDatabase(ausgehend);

                    Completable.mergeArray(c1,c2, c3).
                            observeOn(AndroidSchedulers.mainThread()).
                            doAfterTerminate(() -> loadJobFromDb()).
                            subscribeOn(Schedulers.io()).
                            subscribe(() -> Log.d("CapViewMod", "Maint erfolgreich gelöscht"),
                                    throwable -> Log.e("CapViewMod", "Maint nicht erfolgreich gelöscht", throwable));

                } else {
                    currentTask.getValue().setFirstNodeId(null);

                    Completable c1 = jobRepository.deleteNodeForTaskFromDatabase(taskId, currentNode.getValue().getId());

                    Completable c2 = jobRepository.updateTaskInDatabase(currentTask.getValue());


                    Completable.mergeArray(c1, c2).
                            observeOn(AndroidSchedulers.mainThread()).
                            doAfterTerminate(() -> loadJobFromDb()).
                            subscribeOn(Schedulers.io()).
                            subscribe(() -> Log.d("CapViewMod", "Maint erfolgreich gelöscht"),
                                    throwable -> Log.e("CapViewMod", "Maint nicht erfolgreich gelöscht", throwable));

                }

            //End Node
            } else {
                if (ausgehend == null) {

                    Completable c1 = jobRepository.deleteNodeForTaskFromDatabase(taskId, currentNode.getValue().getId());

                    Completable c2 = jobRepository.deleteEdgeInDatabase(eingehend);

                    Completable.mergeArray(c1, c2).
                            observeOn(AndroidSchedulers.mainThread()).
                            doAfterTerminate(() -> loadJobFromDb()).
                            subscribeOn(Schedulers.io()).
                            subscribe(() -> Log.d("CapViewMod", "Edge erfolgreich gelöscht"),
                                    throwable -> Log.e("CapViewMod", "Edge nicht erfolgreich gelöscht", throwable));

                //Mitte Node
                } else {
                    Edge binder = new Edge(null, null, taskId, eingehend.getFromNodeId(), ausgehend.getToNodeId());

                    Completable c1 = jobRepository.deleteNodeForTaskFromDatabase(taskId, currentNode.getValue().getId());

                    Completable c2 = jobRepository.deleteEdgeInDatabase(eingehend);

                    Completable c3 = jobRepository.deleteEdgeInDatabase(ausgehend);

                    Completable c4 = jobRepository.insertEdgeIntoDatabase(binder);

                    Completable.mergeArray(c1,c2,c3,c4).
                            observeOn(AndroidSchedulers.mainThread()).
                            doAfterTerminate(() -> loadJobFromDb()).
                            subscribeOn(Schedulers.io()).
                            subscribe(() -> Log.d("CapViewMod", "Maint erfolgreich gelöscht"),
                                throwable -> Log.e("CapViewMod", "Maint nicht erfolgreich gelöscht", throwable));

                    // TODO Wie den Rückgabewert behandeln?
                    //jobRepository.insertEdgeIntoDatabase(binder).
                }
            }
        }
    }

    public void createNewWaypoint(String name, String description, Long imageId) {

        Node newWp = Node.createNewWaypoint(name, imageId, currentTask.getValue().getLocationId(), description);
        ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(()->{
                newNodeId.postValue(nodeRepository.insertNodeReturnLong(newWp));
                //nodeRepository.insertNodeIntoDatabase(newWp, taskId).subscribe();
            });
        executor.shutdown();
    }

    public void createNewEdge() {
        Long first = getLastNodeInList();
        nodeRepository.setNodeCrossref(taskId, newNodeId.getValue()).subscribeOn(Schedulers.io()).subscribe();
        Log.d("CapViewMod", "ich habe versucht die crossref beim erstellen einer neuen edge zu speichern");
        if (first != null) {
            Log.d("CapViewMod", "Die LastNode ist" + first.toString());
            Edge newEdge = new Edge();
            newEdge.setFromNodeId(first);
            newEdge.setToNodeId(newNodeId.getValue());
            newEdge.setTaskId(taskId);
            jobRepository.insertEdgeIntoDatabase(newEdge).
                    observeOn(AndroidSchedulers.mainThread()).
                    doAfterTerminate(() ->loadJobFromDb()).
                    subscribeOn(Schedulers.io()).subscribe();

        } else {
            currentTask.getValue().setFirstNodeId(newNodeId.getValue());
            jobRepository.updateTaskInDatabase(currentTask.getValue()).
                    observeOn(AndroidSchedulers.mainThread()).
                    doAfterTerminate(() ->loadJobFromDb()).
                    subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public Long getLastNodeInList() {
        //Hier wird jetzt davon ausgegangen, dass die erste Node ein Waypoint sein muss
        if (!waypointItems.getValue().isEmpty()) {
            Node startNode = null;
            Edge startEdge = null;

            for (Edge e : edgeItems.getValue()) {
                if (e.getFromNodeId() == currentTask.getValue().getFirstNodeId()) {
                    startEdge = e;
                }
            }
            Edge tempedge;
            boolean check = false;

            for (Edge e : edgeItems.getValue()) {
                check = false;
                Long temp = e.getToNodeId();
                for (Edge e2 : edgeItems.getValue()) {
                    if (e2.getFromNodeId() == temp) {
                        check = true;
                        temp = e2.getToNodeId();
                    }
                }
                if (!check) {
                    return e.getToNodeId();
                }
            }
        } else {
            return null;
        }
        return waypointItems.getValue().get(0).getId();
    }

    public void addMaintenanceObjectToRoute() {

    }


    @SuppressLint("CheckResult")
    public void loadJobFromDb(){

        jobRepository.findJobByIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(job -> {
                    requestAllWaypoints();
                    requestAllMaintenanceObj();
                    requestAllEdges();
                    job.setNeedsSyncUpdate(true);
                    jobRepository.updateJobInDatabase(job).subscribeOn(Schedulers.io()).subscribe();
                }).
                subscribeOn(Schedulers.io()).subscribe((job) -> Log.d("Capture", "Retrieved job from database."),
                        throwable -> Log.e("Capture", "Could not retrieve job with JobId = " + jobId + " from database.", throwable));

        jobRepository.findOneTaskByJobIdFromDatabase(jobId).
                observeOn(AndroidSchedulers.mainThread()).
                doAfterSuccess(currentTask::postValue).
                subscribeOn(Schedulers.io()).subscribe((task) -> Log.d("Capture", "Retrieved task from database."),
                        throwable -> Log.e("Capture", "Could not retrieve task from database.", throwable));


        //jobRepository.findOneTaskByIdFromDatabase(taskId)
        //        .observeOn(AndroidSchedulers.mainThread())
        //        .doAfterSuccess(currentTask::postValue)
        //        .subscribeOn(Schedulers.io())
        //        .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Task request successful"),
        //                throwable -> Log.e(CaptureViewModelTAG, "Task request not successful",throwable));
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

        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), taskId)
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
        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), taskId)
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
                            nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), taskId)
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
        nodeRepository.UpdateNodeInDatabase(currentNode.getValue(), taskId)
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
        nodeRepository.findAllWaypointsByTaskIdFromDatabase(taskId)
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(waypointItems::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((Node) -> Log.d(CaptureViewModelTAG, "Node List request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Node List request not successful",throwable));
    }
    @SuppressLint("CheckResult")
    public void requestAllMaintenanceObj(){
        nodeRepository.findAllMaintenanceObjectsByTaskIdFromDatabase(taskId)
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
                .subscribe((Edge) -> Log.d(CaptureViewModelTAG, "Edge List request successful"),
                        throwable -> Log.e(CaptureViewModelTAG, "Edge List request not successful",throwable));
    }
    @SuppressLint("CheckResult")
    public void setCurrentNode(Node node){
        currentNode.setValue(node);
    }


    @SuppressLint("CheckResult")
    public void setCurrentEdge(Edge edge){
        currentEdge.setValue(edge);
        Log.d("CapViewModel", "Die Current Edge ist" + currentEdge.getValue().getId().toString());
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

    public void setJobId(long jobId) {
        this.jobId = jobId;
    }

    // TODO: Implement the ViewModel
}