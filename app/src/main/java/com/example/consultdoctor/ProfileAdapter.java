//package com.example.consultdoctor;
//
//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.android.volley.toolbox.ImageLoader;
//import com.android.volley.toolbox.NetworkImageView;
//
//import java.util.List;
//
//public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder> {
//
//    private List<Doctor> profileList;
//
//    ImageLoader imageLoader;
//    Context context;
//
//    private OnItemClickListener mListener;
//
//
//    public ProfileAdapter(List<Doctor> profileList, Context context) {
//        this.profileList = profileList;
//        this.context = context;
//    }
//
//
//    public interface OnItemClickListener{
//        void onItemClick(int position);
//    }
//    public void setOnItemClickListener(OnItemClickListener listener){
//        mListener = listener;
//
//    }
//    @NonNull
//    @Override
//    public ProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.profile_item_layout,parent,false);
//        return new ProfileViewHolder(view,mListener);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull ProfileViewHolder holder, int position) {
//        holder.fullname.setText(profileList.get(position).getFullname());
//        holder.charge.setText(profileList.get(position).getCharge());
//
//        imageLoader = ImageAdapter.getInstance(context).getImageLoader();
//        imageLoader.get(profileList.get(position).getImagepath(),
//                ImageLoader.getImageListener(
//                        holder.imagePath,//Server Image
//                        R.drawable.rounded_image,//Before loading server image the default showing image.
//                        R.drawable.rounded_image
////                        android.R.drawable.ic_dialog_alert  //Error image if requested image dose not found on server.
//                )
//        );
//        holder.imagePath.setImageUrl(profileList.get(position).getImagepath(),imageLoader);
//
////        holder.imageView.setImageResource(profileList.get(position).getImagepath());
//    }
//
//
//    @Override
//    public int getItemCount() {
//        return profileList.size();
//    }
//
//
//    public static class ProfileViewHolder extends RecyclerView.ViewHolder{
//        public TextView fullname,charge;
//        public NetworkImageView imagePath;
////        ImageView imageView;
//        public ProfileViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
//            super(itemView);
//            fullname = itemView.findViewById(R.id.fullname);
//            charge = itemView.findViewById(R.id.charge);
//            imagePath = itemView.findViewById(R.id.images);
//
//            itemView.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//
//                    int position = getAdapterPosition();
//                    if(position!=RecyclerView.NO_POSITION){
//                        listener.onItemClick(position);
//                    }
//                }
//            });
//        }
//    }
//}











package com.example.consultdoctor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.toolbox.ImageLoader;
import com.android.volley.toolbox.NetworkImageView;

import java.util.List;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder> {

    private List<Doctor> profileList;
    private Context context;
    private ImageLoader imageLoader;
    private OnItemClickListener mListener;

    // Constructor
    public ProfileAdapter(List<Doctor> profileList, Context context) {
        this.profileList = profileList;
        this.context = context;
        this.imageLoader = ImageAdapter.getInstance(context).getImageLoader(); // moved here
    }

    // Click interface
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }

    @NonNull
    @Override
    public ProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.profile_item_layout, parent, false);
        return new ProfileViewHolder(view, mListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileViewHolder holder, int position) {

        Doctor doctor = profileList.get(position);

        // Set name
        holder.fullname.setText(doctor.getFullname());

        // Format charge (avoid null issues)
        String chargeText = doctor.getCharge() != null ? doctor.getCharge() : "0";
        holder.charge.setText("₦ " + chargeText);

        // Load image safely
        String imageUrl = doctor.getImagepath();

        if (!TextUtils.isEmpty(imageUrl)) {
            holder.imagePath.setImageUrl(imageUrl, imageLoader);
        } else {
            holder.imagePath.setDefaultImageResId(R.drawable.rounded_image);
        }
    }

    @Override
    public int getItemCount() {
        return profileList != null ? profileList.size() : 0;
    }

    // ViewHolder class
    public static class ProfileViewHolder extends RecyclerView.ViewHolder {

        public TextView fullname, charge;
        public NetworkImageView imagePath;

        public ProfileViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
            super(itemView);

            fullname = itemView.findViewById(R.id.fullname);
            charge = itemView.findViewById(R.id.charge);
            imagePath = itemView.findViewById(R.id.images);

            // Safe click listener
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();

                    if (listener != null && position != RecyclerView.NO_POSITION) {
                        listener.onItemClick(position);
                    }
                }
            });
        }
    }
}