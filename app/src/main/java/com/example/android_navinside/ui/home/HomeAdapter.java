package com.example.android_navinside.ui.home;


import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import com.example.android_navinside.R;
import com.example.android_navinside.model.Job;



public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.JobHolder> {

    private List<Job> jobs = new ArrayList<>();

    private ListItemClickListener onClickListener;

    Context context;
    ArrayList<Usertestmodel> usertestmodels;


    public HomeAdapter(Context context, ArrayList<Usertestmodel> usertestmodels, ListItemClickListener listener) {
        this.context = context;
        this.usertestmodels = usertestmodels;
        this.onClickListener = listener;
    }

    @NonNull
    @Override
    public JobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        LayoutInflater inflater = LayoutInflater.from(context);
        //View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item, parent,false);
        View view = inflater.inflate(R.layout.job_item, parent, false);
        return new HomeAdapter.JobHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobHolder holder, @SuppressLint("RecyclerView") int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);
        holder.textViewJobName.setText(usertestmodels.get(position).getArea());
        holder.submitJobRedirectNextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle the click event here
                // You can access the position of the clicked item via the 'position' variable
                int clickedPosition = holder.getAdapterPosition();
                if (clickedPosition != RecyclerView.NO_POSITION) {
                    // Ensure that the clicked position is valid
                    NavController navController = Navigation.findNavController((Activity) context, R.id.nav_host_fragment_activity_main);

                    // Navigate to the AuftragsuebersichtFragment using the action
                    navController.navigate(R.id.action_navigation_home_to_auftragsuebersicht);
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return usertestmodels.size();
    }

    public Job getJobById(int position) {
        return this.jobs.get(position);
    }


    // @todo Add remaining xml files to JobHolder
    class JobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView textViewJobName;
        ImageButton submitJobRedirectNextView;

        // grabbing the views from the job_item layout (the row design)
        public JobHolder(@NonNull View itemView) {
            super(itemView);
            this.textViewJobName = itemView.findViewById(R.id.nameOfTask);
            this.submitJobRedirectNextView = itemView.findViewById(R.id.submit_job_redirect_next_view);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (onClickListener != null) {
                        int position = getAdapterPosition();

                        if (position != RecyclerView.NO_POSITION) {
                            onClickListener.onListItemClick(position);
                        }
                    }
                }
            });
        }

    }
}

