package com.example.android_navinside.ui.home;

import android.util.Log;
import com.example.android_navinside.network.*; // Import JobRepository
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import com.example.android_navinside.model.*;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
//import Job when rdy

public class HomeViewModel extends ViewModel {
    private final MutableLiveData<List<Job>> jobs = new MutableLiveData<>();
    private final JobRepository jobRepository;
    private final String TAG = "NavIns";

    public HomeViewModel(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public LiveData<List<Job>> getJobs() {
        return jobs;
    }

    public void synchronizeAllJobs() {
        jobRepository.getAllJobsFromDatabase().enqueue(new JobRepository.Callback() {
            //@Override
            public void onResponse(@NonNull Call<List<Job>> call, @NonNull Response<List<Job>> response) {
                assert response.body() != null;
                jobs.postValue(response.body()); // Update the LiveData with fetched dat
                }
            //@Override
            public void onFailure(@NonNull Call<Job> call, @NonNull Throwable t) {
                Log.e("NavIns", "Could not reach Backend.", t);
                }
        });
    }
    /*
    public void loadAllBooksFromDb() {
        JobRepository.getAllBooksFromDatabase()
                .observeOn(AndroidSchedulers.mainThread())
                .doAfterSuccess(jobs::postValue)
                .subscribeOn(Schedulers.io())
                .subscribe((books) -> Log.d(TAG, "Retrieved books from database."),
                        throwable -> Log.e(TAG, "Could not retrieve books from database.", throwable));
    }
     */
}
