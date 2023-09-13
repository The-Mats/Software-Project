package com.example.android_navinside.ui.capture;

import androidx.lifecycle.ViewModel;

public class CaptureViewModel extends ViewModel {
    public void onSpinnerItemSelected(int spinnerId, String selectedItem) {

        if ("Start".equals(selectedItem)) {

        } else if ("Wegpunkt".equals(selectedItem)) {

        } else if ("Wartungsobjekt".equals(selectedItem)) {

        } else if ("Ende".equals(selectedItem)) {

        }
    }
    // TODO: Implement the ViewModel
}