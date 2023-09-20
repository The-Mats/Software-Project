package com.example.android_navinside.ui.capture;
import com.example.android_navinside.ui.capture.QRCodeReader;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;

import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;

import com.example.android_navinside.R;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;


import com.google.zxing.qrcode.decoder.Decoder;

import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class QrCodeFragment extends Fragment {
    private PreviewView qrcodepreviewView;
    private ImageCapture imageCapture;
    private static final int CAMERA_PERMISSION_CODE = 100;
    private Executor cameraExecutor = Executors.newSingleThreadExecutor();
    private MultiFormatReader multiFormatReader;
    private final Decoder decoder = new Decoder();
    public Bundle modifiedQrBundle = new Bundle();

    private QrCodeViewModel qrCodeViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.qrcodepreview, container, false);

        qrCodeViewModel = new ViewModelProvider(this).get(QrCodeViewModel.class);

        qrcodepreviewView = root.findViewById(R.id.qrcodepreviewView);

        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            // Permission not granted, request it from the user
            ActivityCompat.requestPermissions(requireActivity(), new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        } else {
            // Permission already granted, you can proceed with camera initialization
            startCamera();
        }
        return root;
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        startCamera();

        NavController navController = NavHostFragment.findNavController(this);
        qrCodeViewModel.getQrcodestring().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {

                navController.getPreviousBackStackEntry().getSavedStateHandle().set("qrcode", s);
                Navigation.findNavController(requireView()).navigateUp();
                //String news = new String();
                //news = s;
                //qrCodeViewModel.getQrcodestring().setValue(news);
            }
        });
    }

    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(requireContext());

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(qrcodepreviewView.getSurfaceProvider());

                imageCapture = new ImageCapture.Builder().setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                        .build();

                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                // Set up the ImageAnalysis for QR code decoding
                ImageAnalysis imageAnalysis = new ImageAnalysis.Builder()
                        .setTargetResolution(new Size(640, 480)) // Adjust resolution as needed
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build();

                imageAnalysis.setAnalyzer(cameraExecutor, imageProxy -> {
                    // Convert the imageProxy to bytes (as required by ZXing)
                    ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
                    byte[] data = new byte[buffer.remaining()];
                    buffer.get(data);

                    // Create LuminanceSource for ZXing
                    LuminanceSource source = new PlanarYUVLuminanceSource(
                            data,
                            imageProxy.getWidth(),
                            imageProxy.getHeight(),
                            0,
                            0,
                            imageProxy.getWidth(),
                            imageProxy.getHeight(),
                            false
                    );
                    BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(source));
                    QRCodeReader qrCodeReader = new QRCodeReader();
                    String qrCodeData = "";
                    try {
                        Result result = qrCodeReader.decode(binaryBitmap); // Use the QRCodeReader for decoding
                        // Handle the QR code result from ZXing
                        qrCodeData = result.getText();
                        handleQRCodeData(qrCodeData);
                        Log.d("QRCodeFragment", "QR Code detected: " + qrCodeData);

                    } catch (Exception e) {
                        // No QR code detected by ZXing
                    } finally {
                                if(qrCodeData != null && qrCodeData != ""){
                                    final String finalQrCodeData = qrCodeData;
                                    requireActivity().runOnUiThread(() -> {

                                        qrCodeViewModel.setQrcodestring(finalQrCodeData);
                                        Log.d("QRCodeFragment", "QrCode set to:" + qrCodeViewModel.getObjPosition());

                                        if (getView() != null) {
                                            //Navigation.findNavController(requireView()).navigateUp();
                                        }
                                     });
                                }
                        imageProxy.close();

                    }
                });

                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        this, cameraSelector, preview, imageCapture, imageAnalysis);


            } catch (ExecutionException | InterruptedException e) {
                // Handle exceptions that occurred during camera provider initialization
                e.printStackTrace(); // You can log the exception or take other appropriate actions
                Toast.makeText(requireContext(), "Camera initialization failed", Toast.LENGTH_SHORT).show();
            }

        }, ContextCompat.getMainExecutor(requireContext()));
    }

    private void handleQRCodeData(String qrCodeData) {

        TextView qrCodeTextView = requireView().findViewById(R.id.qrCodeTextView);
        Log.d("QRCodeFragment", "Code detected" + qrCodeData);
        qrCodeTextView.setText("QR Code: " + qrCodeData);
         Toast.makeText(requireContext(), "QR Code: " + qrCodeData, Toast.LENGTH_SHORT).show();
    }




/*
    private void handleBundleContent(Bundle qrBundle, String qrCodeData) {
        qrBundle = getArguments();
        if (qrBundle != null) {
            Long nodeId = qrBundle.getLong("nodeId");
            String QrURL = qrBundle.getString("QrURL");
            Integer SpinnerPos = qrBundle.getInt("SpinnerPos");
            if(qrCodeData!=null&&qrCodeData != "") {
                modifiedQrBundle.putString("QrURL", qrCodeData); // Use qrCodeData here
                modifiedQrBundle.putLong("nodeId", nodeId);
                modifiedQrBundle.putInt("SpinnerPos", SpinnerPos);
                // Update the QrURL in the bundle
                Log.d("nodeId","the data is" );
                Log.d("ModifiedBundleContent", "the bundle content is" + modifiedQrBundle.getString("QrURL") + modifiedQrBundle.getLong("nodeId")+ modifiedQrBundle.getInt("SpinnerPos"));
                Log.d("BundleContentInQrCode", "the bundle content is" + qrBundle.getString("QrURL") + qrBundle.getLong("nodeId") +qrBundle.getInt("SpinnerPos"));
                Log.d("QRCodeFragmentInBundle", "Code detected" + qrCodeData);
                requireActivity().runOnUiThread(() -> {
                    if (getView() != null) {
                        //Navigation.findNavController(requireView()).navigate(R.id.action_qrCodeFragment_to_navigation_capture, modifiedQrBundle);

                    }
                });

            }
        }
    } */
}