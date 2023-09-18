package com.example.android_navinside.ui.capture;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.android_navinside.model.Node;
import com.example.android_navinside.network.job.JobRepository;
import com.example.android_navinside.network.node.NodeRepository;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;


public class CaptureViewModel extends ViewModel {
   // public final NodeRepository nodeRepository;
    private MutableLiveData<String> objName = new MutableLiveData<>();
    private MutableLiveData<Integer> qrUrl = new MutableLiveData<>();
    public MutableLiveData<List> waypointItems = new MutableLiveData<>();
    private Byte[] picture;

    private MutableLiveData<String> description = new MutableLiveData<>();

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
    public LiveData<List> waypointItems() {
        return waypointItems;
    }

    public LiveData<Integer> getSpinnerSelectWaypointSelectionLiveData() {
        return spinnerSelectWaypointSelection;
    }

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
    /*@Inject
    public CaptureViewModel(NodeRepository nodeRepository){
        this.nodeRepository = nodeRepository;
        waypointItems.postValue(new ArrayList<>());
    }*/

    public void setSpinnerSelectWaypointSelection(int selection) {
        this.spinnerSelectWaypointSelection.setValue(selection);
    }
    public void setWaypointItems(List waypointItems){
        this.waypointItems.setValue(waypointItems);
    }
    public void updateWaypoints(){
        // update the Waypoints on edit
    }
    public void buildNode(){

    }
    public void updateAllWaypoints(){
        // on deletion update the entire list
    }
    public void requestAllWaypoints(){

    }
    public void requestWaypoint(){

    }
    public void onSpinnerItemSelected(int spinnerId, String selectedItem) {

        if ("Start".equals(selectedItem)) {

        } else if ("Wegpunkt".equals(selectedItem)) {

        } else if ("Wartungsobjekt".equals(selectedItem)) {

        } else if ("Weg".equals(selectedItem)) {

        }

        if ("placeholderforicon".equals(selectedItem)){
        } else if ("placeholder".equals(selectedItem)){

        }

    }

    // TODO: Implement the ViewModel
}