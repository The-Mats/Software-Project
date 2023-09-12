package com.example.android_navinside.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import com.example.android_navinside.model.*;
//import Job when rdy

public class HomeViewModel extends ViewModel {
    private MutableLiveData<List<Job>> jobs = new MutableLiveData();

    public MutableLiveData<List<Job>> getJobs() {
        return jobs;
    }

    public void synchronizeAllJobs() {
<<<<<<< Updated upstream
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
        });
=======
        //TODO: synchronize jobs here
>>>>>>> Stashed changes
    }
}