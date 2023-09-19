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
import com.example.android_navinside.model.Location;
import com.example.android_navinside.network.interaction.JobWrapper;

import java.util.ArrayList;
import java.util.List;

public class AuftragsuebersichtAdapter extends RecyclerView.Adapter<AuftragsuebersichtAdapter.DetailedJobHolder> {


    private ListItemClickListener onClickListener;

    private List<ObjectData> objectData = new ArrayList<>();
    private Location location;

    Context context;


    public AuftragsuebersichtAdapter(Context context, ListItemClickListener listener) {
        this.context = context;
        this.onClickListener = listener;
    }

    @NonNull
    @Override
    public DetailedJobHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Inflate the layout (Giving a look to the rows)
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_item_with_description, parent, false);
        return new DetailedJobHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DetailedJobHolder holder, @SuppressLint("RecyclerView") int position) {
        //assing values to the views we created in the layout file based on the position of the recycler view
        //Job currentJob = jobs.get(position);

        //Testing Object getter call TODO: Delete when not needed anymore.
/*         if (item != null) {
            Log.d("AdapterDebug", "Job: " + item.getJob() + ", Beschreibung: " + item.getBeschreibung());
        } else {
            Log.e("AdapterDebug", "Item at position " + position + " is null.");
        } */
        holder.textViewDetailedJobName.setText(objectData.get(position).getName());
        holder.textViewJobDescription.setText(objectData.get(position).getDescription());
        //Insert for Location Name
        //holder.textViewLocation.setText(location.getName());
    }


    @Override
    public int getItemCount() {
        //how many items do you want to display on the recycler view
        return this.objectData.size();
    }
    public void setObjectData(List<ObjectData> objectData) {
        this.objectData = objectData;
    }

    public ObjectData getJobById(int position) {

        return this.objectData.get(position);
    }

    public interface ListItemClickListener {
        void onListItemClick(int position);
    }


    // @todo Add remaining xml files to JobHolder
    class DetailedJobHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewDetailedJobName;
        private final TextView textViewJobDescription;
        private final TextView textViewLocation;


        // grabbing the views from the job_item layout (the row design)
        public DetailedJobHolder(@NonNull View itemView) {
            super(itemView);
            this.textViewDetailedJobName = itemView.findViewById(R.id.Name_of_DetailedJob);
            this.textViewJobDescription = itemView.findViewById(R.id.Job_Description);
            this.textViewLocation = itemView.findViewById(R.id.locations_text);
            itemView.setOnClickListener(this);
        }


        @Override
        public void onClick(View view) {
            int position = getAdapterPosition();
            onClickListener.onListItemClick(position);
        }
    }
}


