package com.example.android_navinside.ui.capture;

import android.util.Log;

import androidx.lifecycle.ViewModel;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class CameraViewModel extends ViewModel {

    public int getObjPosition() {
            return objPosition;
        }

        public void setObjPosition(int objPosition) {
            Log.d("QrCodeViewModelTag","objPosition has been set " + objPosition);
            this.objPosition = objPosition;
        }

        private int objPosition;

    @Inject
    public CameraViewModel() { }
}
