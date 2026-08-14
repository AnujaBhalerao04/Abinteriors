package com.example.washim_cityy;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.washim_cityy.Comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

import cz.msebera.android.httpclient.Header;

public class RegistrationActivity extends AppCompatActivity {
    EditText etRegistrationName, etRegistrationMobileNo, etRegistrationEmailId, etRegistrationUserName,
            etRegistrationPassword, etRegistrationConfirmPassword;
    Button btnRegistrationreRegistration;
    AlertDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        etRegistrationName = findViewById(R.id.etRegistrationName);
        etRegistrationMobileNo = findViewById(R.id.etRegistrationMobileNo);
        etRegistrationEmailId = findViewById(R.id.etRegistrationEmailId);
        etRegistrationUserName = findViewById(R.id.etRegistrationUserName);
        etRegistrationPassword = findViewById(R.id.etRegistrationPassword);
        etRegistrationConfirmPassword = findViewById(R.id.etRegistrationConfirmPassword);
        btnRegistrationreRegistration = findViewById(R.id.btnRegistrationreRegistration);

        btnRegistrationreRegistration.setOnClickListener(v -> {
            String name = etRegistrationName.getText().toString().trim();
            String mobile = etRegistrationMobileNo.getText().toString().trim();
            String email = etRegistrationEmailId.getText().toString().trim();
            String username = etRegistrationUserName.getText().toString().trim();
            String password = etRegistrationPassword.getText().toString();
            String confirmPassword = etRegistrationConfirmPassword.getText().toString();

            if (name.isEmpty()) {
                etRegistrationName.setError("Please Enter Your Name");
            } else if (mobile.isEmpty()) {
                etRegistrationMobileNo.setError("Please Enter Mobile No");
            } else if (mobile.length() != 10) {
                etRegistrationMobileNo.setError("Please Enter Mobile No must be 10");
            } else if (email.isEmpty()) {
                etRegistrationEmailId.setError("Please Enter Email No");
            } else if (!email.contains("@") || !email.contains("gmail") || !email.contains(".com")) {
                etRegistrationEmailId.setError("Please Enter Valid Email Id");
            } else if (username.length() < 8) {
                etRegistrationUserName.setError("Please Enter Username More Than 8");
            } else if (!username.matches(".*[A-Z].*")) {
                etRegistrationUserName.setError("Username Must Contain 1 UpperCase");
            } else if (!username.matches(".*[a-z].*")) {
                etRegistrationUserName.setError("Username Must Contain 1 Lower");
            } else if (!username.matches(".*[@#$%^&+=!].*")) {
                etRegistrationUserName.setError("Username Must Contain 1 Special Symbol");
            } else if (password.length() < 8) {
                etRegistrationPassword.setError("Please Enter Password More Than 8");
            } else if (!password.matches(".*[A-Z].*")) {
                etRegistrationPassword.setError("Password Must Contain 1 UpperCase");
            } else if (!password.matches(".*[a-z].*")) {
                etRegistrationPassword.setError("Password Must Contain 1 Lower");
            } else if (!password.matches(".*[@#$%^&+=!].*")) {
                etRegistrationPassword.setError("Password Must Contain 1 Special Symbol");
            } else if (!Objects.equals(confirmPassword, password)) {
                etRegistrationConfirmPassword.setError("Password And Confirm Password Are Not Same");
            } else {
                showProgressDialog("Registration", "Please Wait");
                registerUser(name, mobile, email, username, password);
            }
        });
    }

    private void showProgressDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setCancelable(false);
        progressDialog = builder.create();
        progressDialog.show();
    }

    private void registerUser(String name, String mobile, String email, String username, String password) {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("name", name);
        params.put("mobileno", mobile);
        params.put("emailid", email);
        params.put("username", username);
        params.put("password", password);

        client.post(Urls.registeruserApl, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                try {
                    String message = response.getString("message");
                    String status = response.getString("success");
                    if (Objects.equals(status, "1")) {
                        Toast.makeText(RegistrationActivity.this, "Registration Successfully Done", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(RegistrationActivity.this, HomeActivity.class);
                        startActivity(i);
                        finish();
                    } else {
                        Toast.makeText(RegistrationActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    Toast.makeText(RegistrationActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                String errorMessage = (errorResponse != null) ? errorResponse.toString() : throwable.getMessage();
                Toast.makeText(RegistrationActivity.this, "Error: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
