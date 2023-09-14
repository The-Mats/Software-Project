package com.example.android_navinside.ui.navigation;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class NavigationViewModel extends ViewModel {

    MutableLiveData<Node> currentLocation = new MutableLiveData<Node>();
    // TODO: Implement the ViewModel
}