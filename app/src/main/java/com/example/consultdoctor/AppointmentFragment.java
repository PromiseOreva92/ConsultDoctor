
package com.example.consultdoctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class AppointmentFragment extends Fragment {

    RecyclerView recyclerView;
    private List<Doctor> profileList;
    private ProfileAdapter profileAdapter;

    public AppointmentFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_appointment, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setHasFixedSize(true);

        profileList = new ArrayList<>();
        profileAdapter = new ProfileAdapter(profileList, getContext());
        recyclerView.setAdapter(profileAdapter);

        loadLocalDoctorData(view);

        return view;
    }

    private void loadLocalDoctorData(View view) {
        // ✅ Use regular Java string concatenation instead of triple quotes
        String jsonData = "{ \"doctors\": [" +
                "{\"fullname\": \"Dr. John Smith\", \"email\": \"johnsmith@example.com\", \"phone\": \"08012345678\", \"photo\": \"doctor1.png\"}," +
                "{\"fullname\": \"Dr. Mary Johnson\", \"email\": \"maryjohnson@example.com\", \"phone\": \"08023456789\", \"photo\": \"doctor2.png\"}," +
                "{\"fullname\": \"Dr. James Williams\", \"email\": \"jameswilliams@example.com\", \"phone\": \"08034567890\", \"photo\": \"doctor3.png\"}," +
                "{\"fullname\": \"Dr. Patricia Brown\", \"email\": \"patriciabrown@example.com\", \"phone\": \"08045678901\", \"photo\": \"doctor4.png\"}," +
                "{\"fullname\": \"Dr. Michael Davis\", \"email\": \"michaeldavis@example.com\", \"phone\": \"08056789012\", \"photo\": \"doctor5.png\"}," +
                "{\"fullname\": \"Dr. Linda Miller\", \"email\": \"lindamiller@example.com\", \"phone\": \"08067890123\", \"photo\": \"doctor6.png\"}," +
                "{\"fullname\": \"Dr. Robert Wilson\", \"email\": \"robertwilson@example.com\", \"phone\": \"08078901234\", \"photo\": \"doctor7.png\"}," +
                "{\"fullname\": \"Dr. Elizabeth Moore\", \"email\": \"elizabethmoore@example.com\", \"phone\": \"08089012345\", \"photo\": \"doctor8.png\"}," +
                "{\"fullname\": \"Dr. David Taylor\", \"email\": \"davidtaylor@example.com\", \"phone\": \"08090123456\", \"photo\": \"doctor9.png\"}," +
                "{\"fullname\": \"Dr. Susan Anderson\", \"email\": \"susananderson@example.com\", \"phone\": \"08101234567\", \"photo\": \"doctor10.png\"}" +
                "]}";

        try {
            JSONObject jsonObject = new JSONObject(jsonData);
            JSONArray jsonArray = jsonObject.getJSONArray("doctors");
            String imageBasePath = "https://example.com/images/"; // Change to your real base path

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject json = jsonArray.getJSONObject(i);
                String fullname = json.getString("fullname");
                String location = "Asaba, Delta State";
                String charge = "₦20";
                String email = json.getString("email");
                String phone = json.getString("phone");
                String path = imageBasePath + json.getString("photo");

                profileList.add(new Doctor(fullname, path, location, email, phone, charge));
            }

            profileAdapter.notifyDataSetChanged();

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(view.getContext(), "Error parsing JSON data", Toast.LENGTH_LONG).show();
        }
    }
}
