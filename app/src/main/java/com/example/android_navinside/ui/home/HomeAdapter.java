package com.example.android_navinside.ui.home;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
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

    Context context;
    ArrayList<Usertestmodel> usertestmodels;



    public HomeAdapter(Context context, ArrayList<Usertestmodel> usertestmodels) {
        this.context = context;
        this.usertestmodels = usertestmodels;
    }
    @NonNull
    @Override
    public HomeAdapter.JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        LayoutInflater inflater = LayoutInflater.from(context);
        //View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent,false);
        View view = inflater.inflate(R.layout.job_item,parent,false);
        return new HomeAdapter.JobHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull JobHolder holder, int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);
        holder.textViewJobName.setText(usertestmodels.get(position).getArea());
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return usertestmodels.size();
    }

    public Job getJobById(int position) {
        return this.jobs.get(position);
    }
    public interface ListItemClickListener {
        void onListItemClick(int position);
    }
    // @todo Add remaining xml files to JobHolder
    class JobHolder extends RecyclerView.ViewHolder {
        TextView textViewJobName;
    // grabbing the views from the job_item layout (the row design)
        public JobHolder(@NonNull View itemView) {
            super(itemView);
            textViewJobName = itemView.findViewById(R.id.nameOfTask);

            //this.textViewJobName = itemView.findViewById(R.id.nameOfTask);
        }
        //@Override
        //public void onClick(View view) {
         //   int position = getAdapterPosition();
         //   onClickListener.onListItemClick(position);
        }
    }

