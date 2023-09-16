package com.example.android_navinside.ui.home;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android_navinside.R;
import com.example.android_navinside.model.Job;

import java.util.ArrayList;
import java.util.List;

public class AuftragsuebersichtAdapter extends RecyclerView.Adapter<AuftragsuebersichtAdapter.DetailedJobHolder> {
    private List<Job> detailedjobs = new ArrayList<>();

    private ListItemClickListener onClickListener;

    Context context;
    ArrayList<Jobtestmodel> jobtestmodels;


    public AuftragsuebersichtAdapter(Context context, ArrayList<Jobtestmodel> jobtestmodels, ListItemClickListener listener) {
        this.context = context;
        this.jobtestmodels = jobtestmodels;
        this.onClickListener = listener;
    }

    @NonNull
    @Override
    public DetailedJobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.job_item_with_description, parent, false);
        return new AuftragsuebersichtAdapter.DetailedJobHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DetailedJobHolder holder, @SuppressLint("RecyclerView") int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);
        Jobtestmodel item = jobtestmodels.get(position);
        //Testing Object getter call TODO: Delete when not needed anymore.
        if (item != null) {
            Log.d("AdapterDebug", "Job: " + item.getJob() + ", Beschreibung: " + item.getBeschreibung());
        } else {
            Log.e("AdapterDebug", "Item at position " + position + " is null.");
        }
        holder.textViewDetailedJobName.setText(jobtestmodels.get(position).getJob());
        holder.textViewJobDescription.setText(jobtestmodels.get(position).getBeschreibung());
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return jobtestmodels.size();
    }

    public Job getJobById(int position) {
        return this.detailedjobs.get(position);
    }


    // @todo Add remaining xml files to JobHolder
    class DetailedJobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView textViewDetailedJobName;
        TextView textViewJobDescription;
        Button addWaypoint;

        // grabbing the views from the job_item layout (the row design)
        public DetailedJobHolder(@NonNull View itemView) {
            super(itemView);
            this.textViewDetailedJobName = itemView.findViewById(R.id.Name_of_DetailedJob);
            this.textViewJobDescription = itemView.findViewById(R.id.Job_Description);
            this.addWaypoint = itemView.findViewById(R.id.redirect_to_add_waypoint);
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

        @Override
        public void onClick(View view) {

        }
    }
}


