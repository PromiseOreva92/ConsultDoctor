package com.example.consultdoctor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputLayout;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class RegisterActivity extends AppCompatActivity {
//    String BASE_URL = "consult.slimshaw.com";
    TextInputLayout fullname,email,phone,gender,password,cpassword;
    Button register_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_register);

        fullname = findViewById(R.id.textInputLayoutFullname);
        email = findViewById(R.id.textInputLayoutEmail);
        phone = findViewById(R.id.textInputLayoutPhone);
        gender = findViewById(R.id.textInputLayoutGender);
        password = findViewById(R.id.textInputLayoutPassword);
        cpassword = findViewById(R.id.textInputLayoutCPassword);
        register_btn = findViewById(R.id.reg_button);

        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkData();
            }
        });


        // Your form data

    }

    public void checkData(){
        if(validateFullname() && validateEmail() && validateUsername()
                && validatePhoneNumber() && validatePassword() && matchPassword()){
            registerUser();
        }
    }

    private Boolean validateEmail(){
        String val = email.getEditText().getText().toString().trim();

        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        if(val.isEmpty()){
            email.setError("Field Can not be Empty");
            return false;
        } else if (!val.matches(emailPattern)) {
            email.setError("Invalid Email Address");
            return false;
        } else{
            email.setError(null);
            return true;
        }
    }

    private Boolean validatePassword(){
        String val = password.getEditText().getText().toString().trim();
        if(val.isEmpty()) {
            password.setError("Field Can not be Empty");
            return false;
        }else{
            password.setError(null);
            return true;
        }
    }

    private boolean validatePhoneNumber() {
        String val = phone.getEditText().getText().toString().trim();
        String checkspaces = "\\d+";
        if (val.isEmpty()) {
            phone.setError("Enter valid phone number");
            return false;
        } else if (!val.matches(checkspaces)) {
            phone.setError("Non Digits are not allowed!");
            return false;
        } else {
            phone.setError(null);
            phone.setErrorEnabled(false);
            return true;
        }
    }

    private boolean validateFullname() {
        String val = fullname.getEditText().getText().toString().trim();

        if (val.isEmpty()) {
            fullname.setError("Field can not be empty");
            return false;
        }  else {
            fullname.setError(null);
            fullname.setErrorEnabled(false);
            return true;
        }
    }

    private boolean validateUsername() {
        String val = gender.getEditText().getText().toString().trim();

        if (val.isEmpty()) {
            gender.setError("Field can not be empty");
            return false;
        }  else {
            gender.setError(null);
            gender.setErrorEnabled(false);
            return true;
        }
    }

    private boolean matchPassword(){
        String val = password.getEditText().getText().toString().trim();
        String cval = cpassword.getEditText().getText().toString().trim();
        if (val.equals(cval)) {
            password.setError(null);
            password.setEnabled(false);
            return true;
        }else{
            password.setError("Password Mismatch");
            return false;

        }
    }

    private void registerUser() {
        register_btn.setText("Please Wait!!!");
        register_btn.setEnabled(false);
        String url = "https://consult.slimshaw.com/api/register_patient";
        String fullnametext = fullname.getEditText().getText().toString().trim();
        String emailtext = email.getEditText().getText().toString().trim();
        String gendertext = gender.getEditText().getText().toString().trim();
        String phonetext = phone.getEditText().getText().toString().trim();
        String passwordtext = password.getEditText().getText().toString().trim();
        RequestQueue queue = Volley.newRequestQueue(RegisterActivity.this);

        StringRequest request = new StringRequest(Request.Method.POST, url, new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.e("TAG", "RESPONSE IS " + response);
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    // on below line we are displaying a success toast message.
                    String message = jsonObject.getString("message");
                    if (message.equals("success")) {
                        Toast.makeText(RegisterActivity.this,"Registration Complete",Toast.LENGTH_LONG).show();
                        JSONObject details = jsonObject.getJSONObject("details");
                        SharedPreferences sharedPreferences = getSharedPreferences("MyDetails", RegisterActivity.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("fullname", jsonObject.getString("fullname"));
                        editor.putString("username", jsonObject.getString("username"));
                        editor.putString("email", jsonObject.getString("email"));
                        editor.putString("phone", jsonObject.getString("phone"));
                        editor.putString("id", jsonObject.getString("id"));
                        editor.apply();
                        Intent intent = new Intent(RegisterActivity.this,HomeActivity.class);
                        startActivity(intent);
                    }else{
                        Toast.makeText(RegisterActivity.this,message,Toast.LENGTH_LONG).show();
                    }

                    register_btn.setText("Create Account");
                    register_btn.setEnabled(true);
                } catch (JSONException e) {

                    e.printStackTrace();
                    register_btn.setText("Create Account");
                    register_btn.setEnabled(true);
                }
                // and setting data to edit text as empty
            }
        }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                // method to handle errors.
                Toast.makeText(RegisterActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show();
                register_btn.setText("Create Account");
                register_btn.setEnabled(true);
            }
        }) {
            @Override
            public String getBodyContentType() {
                // as we are passing data in the form of url encoded
                // so we are passing the content type below
                return "application/x-www-form-urlencoded; charset=UTF-8";
            }


            @Override
            protected Map<String, String> getParams() {

                // below line we are creating a map for storing
                // our values in key and value pair.
                Map<String, String> params = new HashMap<String, String>();

                // on below line we are passing our
                // key and value pair to our parameters.
                params.put("fullname", fullnametext);
                params.put("gender", gendertext);
                params.put("email", emailtext);
                params.put("phone", phonetext);
                params.put("password", passwordtext);

                // at last we are returning our params.
                return params;
            }
        };
        // below line is to make
        // a json object request.
        request.setRetryPolicy(new RetryPolicy() {
            @Override
            public int getCurrentTimeout() {
                return 50000;
            }


            @Override
            public int getCurrentRetryCount() {
                return 50000;
            }

            @Override
            public void retry(VolleyError error) throws VolleyError {

            }
        });

        queue.add(request);

    }



}