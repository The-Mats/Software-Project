package com.example.android_navinside.ui.capture;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.android_navinside.R;


public class CaptureFragment extends Fragment {

    private Spinner spinner;
    private CaptureViewModel viewModel;
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_capture, container, false);

        spinner = root.findViewById(R.id.spinner_point_type);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                //@todo investigate usage
                requireContext(),
                R.array.spinner_items,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(CaptureViewModel.class);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectItemView, int position, long id) {
                String selectedItem = parentView.getItemAtPosition(position).toString();
                viewModel.onSpinnerItemSelected(selectedItem);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        return root;
    }
}