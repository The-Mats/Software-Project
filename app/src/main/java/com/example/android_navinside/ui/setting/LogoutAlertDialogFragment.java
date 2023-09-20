package com.example.android_navinside.ui.setting;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_navinside.R;

public class LogoutAlertDialogFragment extends DialogFragment {
    public static final String TAG = "LOADFrag";

    private SettingViewModel settingViewModel;

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        settingViewModel = new ViewModelProvider(getParentFragment()).get(SettingViewModel.class);

        // Use the Builder class for convenient dialog construction
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage("Sie müssen die Datenbank synchronisieren oder Sie löschen ihr Änderungen")
               .setTitle("Synchronisierung benötigt")
               .setPositiveButton("Ja, DB loeschen", new DialogInterface.OnClickListener() {
                   public void onClick(DialogInterface dialog, int id) {
                        settingViewModel.setLOADResult(true);
                   }
               })
               .setNegativeButton("Abbrechen", new DialogInterface.OnClickListener() {
                   public void onClick(DialogInterface dialog, int id) {
                       settingViewModel.setLOADResult(false);
                   }
               });
        // Create the AlertDialog object and return it
        return builder.create();

    }

}
