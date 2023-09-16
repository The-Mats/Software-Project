package com.example.android_navinside.ui.home;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android_navinside.databinding.AuftragsUebersichtBinding;

public class AuftragsuebersichtFragment extends Fragment {

    private AuftragsUebersichtBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        // Das übergeordnete onCreateView-Methode aufrufen
        super.onCreateView(inflater, container, savedInstanceState);

        // Das Binding-Objekt initialisieren und das Layout aufblasen
        binding = AuftragsUebersichtBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Die aufgeblasene Ansicht zurückgeben
        return root;
    }
}
