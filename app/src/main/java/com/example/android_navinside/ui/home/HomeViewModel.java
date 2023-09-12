package com.example.android_navinside.ui.home;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import com.example.android_navinside.model.*;

import retrofit2.Call;
//import Job when rdy

public class HomeViewModel extends ViewModel {
    private final MutableLiveData<List<Job>> jobs = new MutableLiveData<>();
    private final JobRepository jobRepository;
    private final String TAG = "NavIns";

    public HomeViewModel(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
        jobs = jobRepository.getAllJobsFromDatabase();
    }

    public LiveData<List<Job>> getJobs() {
        return jobs;
    }
    public MutableLiveData<List<Job>> getJobs() {

        return jobs;
    }

    public void synchronizeAllJobs() {
        jobRepository.fetchJobs(new JobRepository.Callback() {
            @Override
            public void onResponse(@NonNull Call<List<Job>> call, @NonNull Response<List<Job>> response) {
                if (response.isSuccessful()) {
                    List<Job> fetchedJobs = response.body();
                    jobs.postValue(fetchedJobs); // Update the LiveData with fetched data
                } else {
                    Log.e(TAG, "Failed to fetch jobs: " + response.message());
                }
            }
            @Override
            public void onFailure(@NonNull Call<Job> call, @NonNull Throwable t) {
                Log.e("NavIns", "Could not update Job.", t);

                }
            }
        });
    }