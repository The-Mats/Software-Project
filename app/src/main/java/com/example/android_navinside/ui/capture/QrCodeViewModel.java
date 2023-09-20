package com.example.android_navinside.ui.capture;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class QrCodeViewModel extends ViewModel {

    public void setQrcodestring(String qrcodestring) {
        Log.d("QrCodeViewModelTag","qrcodestring has been set "+ qrcodestring);
        this.qrcodestring.setValue(qrcodestring);
    }

    public MutableLiveData<String> getQrcodestring() {
        return qrcodestring;
    }

    private MutableLiveData<String> qrcodestring = new MutableLiveData<String>();

    public int getObjPosition() {
        return objPosition;
    }

    public void setObjPosition(int objPosition) {
        Log.d("QrCodeViewModelTag","objPosition has been set " + objPosition);
        this.objPosition = objPosition;
    }

    private int objPosition;

    @Inject
    public QrCodeViewModel() { }
}
