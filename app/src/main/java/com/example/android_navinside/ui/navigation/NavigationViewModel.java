package com.example.android_navinside.ui.navigation;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.android_navinside.model.Waypoint;
import java.util.ArrayList;
import java.util.List;
//import Waypoint
public class NavigationViewModel extends ViewModel {
    private MutableLiveData<Waypoint> currentWaypoint = new MutableLiveData<>();

    public MutableLiveData<Waypoint> getCurrentWaypoint() {
        if (currentWaypoint == null) {
            currentWaypoint = new MutableLiveData<>();
        }
        return currentWaypoint;
    }

    public void changeWaypoint() {
        // Implement waypoint change logic here
    }

    public void submitMaintenanceObject() {
        // Implement maintenance object submission logic here
    }

    public void identifyMaintenanceObject() {
        // Implement maintenance object identification logic here
    }
}