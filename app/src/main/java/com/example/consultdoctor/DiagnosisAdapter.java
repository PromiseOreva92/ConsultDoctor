package com.example.consultdoctor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.toolbox.ImageLoader;

import java.util.List;

public class DiagnosisAdapter extends RecyclerView.Adapter<DiagnosisAdapter.DiagnosisViewHolder> {
    private List<DiagnosisResult> diagnosisList;

    ImageLoader imageLoader;
    Context context;

    private OnItemClickListener mListener;


    public DiagnosisAdapter(List<DiagnosisResult> diagnosisList, Context context) {
        this.diagnosisList = diagnosisList;
        this.context = context;
    }


    public interface OnItemClickListener{
        void onItemClick(int position);
    }
    public void setOnItemClickListener(OnItemClickListener listener){
        mListener = listener;

    }
    @NonNull
    @Override
    public DiagnosisViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.diagnosis_item_layout,parent,false);
        return new DiagnosisViewHolder(view,mListener);
    }

    @Override
    public void onBindViewHolder(@NonNull DiagnosisViewHolder holder, int position) {
        holder.date.setText(diagnosisList.get(position).getCreated_at());
        holder.log_number.setText(diagnosisList.get(position).getLog());
        holder.result.setText(diagnosisList.get(position).getResult());
    }


    @Override
    public int getItemCount() {
        return diagnosisList.size();
    }


    public static class DiagnosisViewHolder extends RecyclerView.ViewHolder{
        public TextView date,log_number,result;

        public DiagnosisViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
            super(itemView);
            date = itemView.findViewById(R.id.date);
            log_number = itemView.findViewById(R.id.log_number);
            result = itemView.findViewById(R.id.result);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    int position = getAdapterPosition();
                    if(position!=RecyclerView.NO_POSITION){
                        listener.onItemClick(position);
                    }
                }
            });
        }
    }
}
