//package com.example.consultdoctor;
//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.view.MenuItem;
//import android.view.View;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.ActionBarDrawerToggle;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.widget.Toolbar;
//import androidx.core.view.GravityCompat;
//import androidx.drawerlayout.widget.DrawerLayout;
//import androidx.fragment.app.Fragment;
//import androidx.fragment.app.FragmentManager;
//import androidx.fragment.app.FragmentTransaction;
//
//import com.google.android.material.bottomnavigation.BottomNavigationView;
//import com.google.android.material.floatingactionbutton.FloatingActionButton;
//import com.google.android.material.navigation.NavigationBarView;
//import com.google.android.material.navigation.NavigationView;
//
//import org.json.JSONException;
//import org.json.JSONObject;
//
//public class HomeActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
//
//    DrawerLayout drawerLayout;
//    BottomNavigationView bottomNavigationView;
//    FragmentManager fragmentManager;
//    Toolbar toolbar;
//    FloatingActionButton floatingActionButton;
//    TextView welcome, fullname;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_home);
//
//
//
//
//
//        floatingActionButton = findViewById(R.id.floatingActionButton);
//        toolbar = findViewById(R.id.toolbar);
//        setSupportActionBar(toolbar);
//        drawerLayout = findViewById(R.id.drawer_layout);
//
//        ActionBarDrawerToggle toogle = new ActionBarDrawerToggle
//                (this,drawerLayout, toolbar,
//                R.string.open_nav,R.string.close_nav);
//
//        drawerLayout.addDrawerListener(toogle);
//        toogle.syncState();
//
//        NavigationView navigationView =findViewById(R.id.navigator_drawer);
//
//        // Retrieve JSON string from Shared Preferences
//        SharedPreferences sharedPreferences = getSharedPreferences("MyDetails", HomeActivity.MODE_PRIVATE);
//        String fullNamePref = sharedPreferences.getString("fullname", "");
//        String username = sharedPreferences.getString("username", "");
//        // Convert the saved string back to JSON object/array
//        if (fullname != null) {
//            try {
//                JSONObject jsonFullnameObject = new JSONObject(fullNamePref); // For JSON object
//                JSONObject jsonUsernameObject = new JSONObject(username); // For JSON object
//                // JSONArray jsonArray = new JSONArray(savedJsonString); // For JSON array
//
//                String username_text = jsonUsernameObject.getString("username");
//
//                MenuItem menuItem = navigationView.getMenu().findItem(R.id.welcome);
//
//                if (menuItem != null) {
//                    menuItem.setTitle("Welcome "+ username_text); // Replace "New Title" with your desired text
//                }
//
//                // Use jsonObject or jsonArray as needed
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//
//
//
//        navigationView.setNavigationItemSelectedListener(this);
//
//        bottomNavigationView = findViewById(R.id.bottom_navigation);
//        bottomNavigationView.setBackground(null);
//        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
//
//            @Override
//            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
//                int itemId = item.getItemId();
//                if(itemId == R.id.diagnosis_fragment){
//                    openFragment(new DiagnosisFragment());
//                    return true;
//                }else if(itemId == R.id.faq_fragment){
//                    openFragment(new FaqFragment());
//                    return true;
//                }else if(itemId == R.id.home_fragment){
//                    openFragment(new HomeFragment());
//                    return true;
//                }else if(itemId == R.id.doctor_fragment){
//                    openFragment(new AppointmentFragment());
//                    return true;
//                }
//                return false;
//            }
//        });
//
//        fragmentManager = getSupportFragmentManager();
//        openFragment(new HomeFragment());
//        floatingActionButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                startActivity(new Intent(HomeActivity.this,DiagnosisActivity.class));
//            }
//        });
//    }
//
//    @Override
//    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
//        int itemId = item.getItemId();
//        if(itemId == R.id.profile_fragment){
//            Intent intent = new Intent(HomeActivity.this,LoginActivity.class);
//            startActivity(intent);
//        }else if(itemId == R.id.health_fragment){
//            openFragment(new HealthCentreFragment());
//        }
//        drawerLayout.closeDrawer(GravityCompat.START);
//        return true;
//    }
//
//    public void onBackPressedDispatcher() {
//        if(drawerLayout.isDrawerOpen(GravityCompat.START)){
//            drawerLayout.closeDrawer(GravityCompat.START);
//        }else{
//            super.onBackPressed();
//        }
//
//    }
//
//    private void openFragment(Fragment fragment){
//        FragmentTransaction transaction = fragmentManager.beginTransaction();
//        transaction.replace(R.id.fragment_container,fragment);
//        transaction.commit();
//    }
//}



























package com.example.consultdoctor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawerLayout;
    BottomNavigationView bottomNavigationView;
    FragmentManager fragmentManager;
    Toolbar toolbar;
    FloatingActionButton floatingActionButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_home);

        floatingActionButton = findViewById(R.id.floatingActionButton);
        toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("");
//        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.open_nav, R.string.close_nav
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = findViewById(R.id.navigator_drawer);

        // Retrieve data from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("MyDetails", MODE_PRIVATE);
        String fullNamePref = sharedPreferences.getString("fullname", "");
        String username = sharedPreferences.getString("username", "");

        // Set welcome text
        if (username != null && !username.isEmpty()) {
            MenuItem menuItem = navigationView.getMenu().findItem(R.id.welcome);
            if (menuItem != null) {
                menuItem.setTitle("Welcome " + username);
            }
        }

        navigationView.setNavigationItemSelectedListener(this);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setBackground(null);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.diagnosis_fragment) {
                    openFragment(new DiagnosisFragment());
                    return true;
                } else if (itemId == R.id.faq_fragment) {
                    openFragment(new FaqFragment());
                    return true;
                } else if (itemId == R.id.home_fragment) {
                    openFragment(new HomeFragment());
                    return true;
                } else if (itemId == R.id.doctor_fragment) {
                    openFragment(new AppointmentFragment());
                    return true;
                }

                return false;
            }
        });

        fragmentManager = getSupportFragmentManager();
        openFragment(new HomeFragment());

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, DiagnosisActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.profile_fragment) {
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
        } else if (itemId == R.id.health_fragment) {
            openFragment(new HealthCentreFragment());
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    public void onBackPressedDispatcher() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    private void openFragment(Fragment fragment) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}