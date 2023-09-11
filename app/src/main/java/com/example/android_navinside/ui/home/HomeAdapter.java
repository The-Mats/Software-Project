package com.example.android_navinside.ui.home;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import java.util.ArrayList;
import java.util.List;
import com.example.android_navinside.R;

public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.JobHolder> {

    private List<Job> jobs = new ArrayList<>();
    private final ListItemClickListener onClickListener;

    @NonNull
    @Override
    public JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent,false);
         return new JobHolder(itemView);
     }
    public void onBindViewHolder(@NonNull JobHolder holder, int position) {
        Job currentJob = jobs.getItem(position);
        holder.bind(currentJob);
        //holder.text_home.setText(currentJob.getTitle());

    }
    public Job getJobById(int position){
        return this.jobs.get(position);
    }

}


