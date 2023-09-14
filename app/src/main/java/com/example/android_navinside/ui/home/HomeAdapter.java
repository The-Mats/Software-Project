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



public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.JobHolder> {

    private List<Job> jobs = new ArrayList<>();

    private final ListItemClickListener onClickListener;

    public HomeAdapter(ListItemClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
    @NonNull
    @Override
    public JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent,false);
        return new JobHolder(itemView);
    }
    @Override
    public void onBindViewHolder(@NonNull JobHolder holder, int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);
        holder.textViewJobName.setText(
                String.format("test")
        );
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return this.jobs.size();
    }

    public Job getJobById(int position) {
        return this.jobs.get(position);
    }
    public interface ListItemClickListener {
        void onListItemClick(int position);
    }
    // @todo Add remaining xml files to JobHolder
    class JobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewJobName;
    // grabbing the views from the job_item layout (the row design)
        public JobHolder(@NonNull View itemView) {
            super(itemView);
            this.textViewJobName = itemView.findViewById(R.id.nameOfTask);
            itemView.setOnClickListener(this);
        }
        @Override
        public void onClick(View view) {
            int position = getAdapterPosition();
            onClickListener.onListItemClick(position);
        }
    }
}
