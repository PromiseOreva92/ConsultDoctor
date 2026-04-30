//package com.example.consultdoctor;
//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.util.Log;
//import android.view.View;
//import android.widget.Button;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.android.volley.Request;
//import com.android.volley.RequestQueue;
//import com.android.volley.RetryPolicy;
//import com.android.volley.VolleyError;
//import com.android.volley.toolbox.StringRequest;
//import com.android.volley.toolbox.Volley;
//import com.google.android.material.textfield.TextInputLayout;
//
//import org.json.JSONException;
//import org.json.JSONObject;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class LoginActivity extends AppCompatActivity {
//
//    TextInputLayout email,password;
//    Button signin_button;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_login);
//        email = findViewById(R.id.textInputLayoutEmail);
//        password = findViewById(R.id.textInputLayoutPassword);
//        signin_button = findViewById(R.id.signin_button);
//
//
//        TextView textView = findViewById(R.id.registerLink);
//        textView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
//                startActivity(intent);
//
//            }
//        });
//
//        signin_button.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                checkData();
//            }
//        });
//    }
//
//    public void checkData(){
//        if(validateEmail() && validatePassword()){
//            authUser();
//        }
//    }
//
//
//    private boolean validateEmail() {
//        String val = email.getEditText().getText().toString().trim();
//
//        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
//        if(val.isEmpty()){
//            email.setError("Field Can not be Empty");
//            return false;
//        } else if (!val.matches(emailPattern)) {
//            email.setError("Invalid Email Address");
//            return false;
//        } else{
//            email.setError(null);
//            return true;
//        }
//    }
//    private Boolean validatePassword(){
//        String val = password.getEditText().getText().toString().trim();
//        if(val.isEmpty()) {
//            password.setError("Field Can not be Empty");
//            return false;
//        }else{
//            password.setError(null);
//            return true;
//        }
//    }
//    private void authUser() {
//        signin_button.setText("Please Wait!!!");
//
//        signin_button.setEnabled(false);
//        String url = "https://consult.slimshaw.com/api/login_patient";
//        String emailtext = email.getEditText().getText().toString().trim();
//        String passwordtext = password.getEditText().getText().toString().trim();
//        RequestQueue queue = Volley.newRequestQueue(LoginActivity.this);
////
//        StringRequest request = new StringRequest(Request.Method.POST, url, new com.android.volley.Response.Listener<String>() {
//            @Override
//            public void onResponse(String response) {
//                Log.e("TAG", "RESPONSE IS " + response);
//                try {
//                    JSONObject jsonObject = new JSONObject(response);
//
//                    String message = jsonObject.getString("status");
//
//                    if(message.equals("success")){
//
//                        JSONObject details = jsonObject.getJSONObject("details");
//                        SharedPreferences sharedPreferences = getSharedPreferences("MyDetails", LoginActivity.MODE_PRIVATE);
//                        SharedPreferences.Editor editor = sharedPreferences.edit();
//                        editor.putString("fullname", jsonObject.getString("fullname"));
//                        editor.putString("username", jsonObject.getString("username"));
//                        editor.putString("email", jsonObject.getString("email"));
//                        editor.putString("phone", jsonObject.getString("phone"));
//                        editor.putString("id", jsonObject.getString("id"));
//                        editor.apply();
//
//                        Intent intent = new Intent(LoginActivity.this,HomeActivity.class);
//                        startActivity(intent);
//
//                    }
//
//                    else if(message.equals("failed")){
//                        Toast.makeText(LoginActivity.this, "Incorrect Username or Password", Toast.LENGTH_LONG).show();
//                        signin_button.setText("Login");
//                        signin_button.setEnabled(true);
//                    }else{
//                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_LONG).show();
//                    }
//
//                    signin_button.setText("Login");
//                    signin_button.setEnabled(true);
//
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                // and setting data to edit text as empty
//            }
//        }, new com.android.volley.Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                // method to handle errors.
//                Toast.makeText(LoginActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
//                signin_button.setText("LOGIN");
//                signin_button.setEnabled(true);
//            }
//        }) {
//            @Override
//            public String getBodyContentType() {
//                // as we are passing data in the form of url encoded
//                // so we are passing the content type below
//                return "application/x-www-form-urlencoded; charset=UTF-8";
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//
//                // below line we are creating a map for storing
//                // our values in key and value pair.
//                Map<String, String> params = new HashMap<String, String>();
//
//                // on below line we are passing our
//                // key and value pair to our parameters.
//                params.put("username", emailtext);
//                params.put("password", passwordtext);
//
//                // at last we are returning our params.
//                return params;
//            }
//        };
//        // below line is to make
//        // a json object request.
//
//        request.setRetryPolicy(new RetryPolicy() {
//            @Override
//            public int getCurrentTimeout() {
//                return 50000;
//            }
//
//
//            @Override
//            public int getCurrentRetryCount() {
//                return 50000;
//            }
//
//            @Override
//            public void retry(VolleyError error) throws VolleyError {
//
//            }
//        });
//
//        queue.add(request);
//
//    }
//
//}


package com.example.consultdoctor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputLayout;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    TextInputLayout email, password;
    Button signin_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.textInputLayoutEmail);
        password = findViewById(R.id.textInputLayoutPassword);
        signin_button = findViewById(R.id.signin_button);

        TextView textView = findViewById(R.id.registerLink);
        textView.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });

        signin_button.setOnClickListener(v -> checkData());
    }

    public void checkData() {
        if (validateEmail() && validatePassword()) {
            authUser();
        }
    }

    private boolean validateEmail() {
        String val = email.getEditText() != null ?
                email.getEditText().getText().toString().trim() : "";

        if (val.isEmpty()) {
            email.setError("Field cannot be empty");
            return false;
        }

        if (!val.matches("[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+")) {
            email.setError("Invalid Email Address");
            return false;
        }

        email.setError(null);
        return true;
    }

    private boolean validatePassword() {
        String val = password.getEditText() != null ?
                password.getEditText().getText().toString().trim() : "";

        if (val.isEmpty()) {
            password.setError("Field cannot be empty");
            return false;
        }

        password.setError(null);
        return true;
    }

    private void authUser() {

        signin_button.setText("Please Wait...");
        signin_button.setEnabled(false);

        String url = "https://consult.slimshaw.com/api/login_patient";

        String emailtext = email.getEditText().getText().toString().trim();
        String passwordtext = password.getEditText().getText().toString().trim();

        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {

                    Log.e("LOGIN_RESPONSE", response);

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {

                            JSONObject details = jsonObject.getJSONObject("details");

                            SharedPreferences prefs = getSharedPreferences("MyDetails", MODE_PRIVATE);
                            SharedPreferences.Editor editor = prefs.edit();

                            editor.putString("fullname", details.getString("fullname"));
                            editor.putString("username", details.getString("username"));
                            editor.putString("email", details.getString("email"));
                            editor.putString("phone", details.getString("phone"));
                            editor.putString("id", details.getString("id"));
                            editor.apply();

                            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                            finish();

                        } else {
                            Toast.makeText(this, "Incorrect Username or Password", Toast.LENGTH_LONG).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Response error", Toast.LENGTH_LONG).show();
                    }

                    signin_button.setText("Login");
                    signin_button.setEnabled(true);
                },

                error -> {
                    Toast.makeText(this, "Network Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    signin_button.setText("Login");
                    signin_button.setEnabled(true);
                }
        );

        request.setRetryPolicy(new DefaultRetryPolicy(
                30000,
                0,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        queue.add(request);
    }
}