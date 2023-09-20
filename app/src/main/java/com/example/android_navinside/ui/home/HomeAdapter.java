package com.example.android_navinside.ui.home;


import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import com.example.android_navinside.ui.home.HomeViewModel;
import com.example.android_navinside.R;
import com.example.android_navinside.model.Job;


public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.JobHolder> {



    ArrayList<JobData> joblist = new ArrayList();

    private ListItemClickListener onClickListener;


    ArrayList<JobData> usertestmodels;


    public HomeAdapter(ListItemClickListener listener) {
        
        this.onClickListener = listener;
    }

    public void setJobList(ArrayList<JobData> joblist) {
        Log.d("HomeAdapSetJobList", joblist.get(0).getName().toString());
        this.joblist = joblist;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        //LayoutInflater inflater = LayoutInflater.from(context);
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent, false);
        return new JobHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobHolder holder, @SuppressLint("RecyclerView") int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);
        Log.d("Wrapper", joblist.get(position).getName());
        holder.textViewJobName.setText(joblist.get(position).getName());
        holder.textViewAmountObjects.setText(joblist.get(position).getObjectamount() + " Objekte");
        // TODO: connect Objectamount
        //holder.textViewJobName.setText(joblist.get(position).getName());
        
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return joblist.size();
    }

    public JobData getJobById(int position) {
        return this.joblist.get(position);
    }

    public interface ListItemClickListener {
        void onListItemClick(int position);
    }

    // @todo Add remaining xml files to JobHolder
    class JobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewJobName;

        private final TextView textViewAmountObjects;
        //private final ImageButton submitJobRedirectNextView;

        // grabbing the views from the job_item layout (the row design)
        public JobHolder(@NonNull View itemView) {
            super(itemView);
            this.textViewJobName = itemView.findViewById(R.id.nameOfTask);
            this.textViewAmountObjects = itemView.findViewById(R.id.total_amount_maintenanceobjects);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            int position = getAdapterPosition();
            onClickListener.onListItemClick(position);
        }
    }
}

