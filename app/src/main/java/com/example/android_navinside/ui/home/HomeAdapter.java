package com.example.android_navinside.ui.home;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import com.example.android_navinside.R;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.User;


public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.JobHolder> {

    private List<Job> jobs = new ArrayList<>();
    private final ListItemClickListener onClickListener;

    public HomeAdapter(ListItemClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
    @NonNull
    @Override
    public JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent,false);
         return new JobHolder(itemView);
     }
     @Override
     public void onBindViewHolder(@NonNull JobHolder holder, int position) {
        Job currentJob = jobs.get(position);
        holder.textHome.setText(
                String.format("Willkommen %s, hier sind deine aktuellen Jobs:", User.getUser().getName())
        );
        //holder.text_home.setText(currentJob.getTitle());
    }
    @Override
    public int getItemCount() {
        return this.jobs.size();
    }
    public Job getJobById(int position){
        return this.jobs.get(position);
    }
    public interface ListItemClickListener {
        void onListItemClick(int position);
    }
    // @todo Add remaining xml files to JobHolder
    class JobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textHome;

        public JobHolder(@NonNull View itemView) {
            super(itemView);
            this.textHome = itemView.findViewById(R.id.text_view_adress);
            itemView.setOnClickListener(this);
        }
        @Override
        public void onClick(View view) {
            int position = getAdapterPosition();
            onClickListener.onListItemClick(position);
        }
    }
}


