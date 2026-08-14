package com.example.abinteriorsdesign;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.example.abinteriorsdesign.comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

import cz.msebera.android.httpclient.Header;

public class ResgistrationActivity extends AppCompatActivity
{
    EditText etregistartionName, etregistrationEmailId, etregistartionphoneNumber, etregistartionUserName, etRegistartionPassword, etRegistartionConfirmPassword;
    Button btnRegistartionLogin;
    ProgressDialog progressDialog;
    LottieAnimationView lottieRegistrationAnimationView;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resgistration);

        lottieRegistrationAnimationView = findViewById(R.id.lottieRegistrationAnimationView);
        etregistartionName = findViewById(R.id.etregistartionName);
        etregistrationEmailId = findViewById(R.id.etregistrationEmailId);
        etregistartionphoneNumber = findViewById(R.id.etregistartionphoneNumber);
        etregistartionUserName = findViewById(R.id.etregistartionUserName);
        etRegistartionPassword = findViewById(R.id.etRegistartionPassword);
        etRegistartionConfirmPassword = findViewById(R.id.etRegistartionConfirmPassword);
        btnRegistartionLogin = findViewById(R.id.btnRegistartionLogin);

        btnRegistartionLogin.setOnClickListener(new View.OnClickListener()
        {

            @SuppressLint("MissingSuperCall")
            @Override
            public void onClick(View v) {
                if (etregistartionName.getText().toString().isEmpty())
                {
                    etregistartionName.setError("Please Enter Your Name");
                }
                else if (etregistartionphoneNumber.getText().toString().isEmpty())
                {
                    etregistartionphoneNumber.setError("Please Enter Mobile No");
                }
                else if (etregistartionphoneNumber.getText().toString().length() != 10)
                {
                    etregistartionphoneNumber.setError("Please Enter Mobile No must be 10");
                }
                else if (etregistrationEmailId.getText().toString().isEmpty())
                {
                    etregistrationEmailId.setError("Please Enter Email No");
                }
                else if (!etregistrationEmailId.getText().toString().contains("@") || !etregistrationEmailId.getText().toString().contains(".com") || !etregistrationEmailId.getText().toString().contains("gmail"))
                {
                    etregistrationEmailId.setError("Please Enter Vaild Email Id");
                }
                else if (etregistartionUserName.getText().toString().length() < 8)
                {
                    etregistartionUserName.setError("Please Enter Usernmae  More Than 8 ");
                }
                else if (!etregistartionUserName.getText().toString().matches(".*[A-Z].*"))
                {
                    etregistartionUserName.setError("Username Must Contain 1 UpperCase");
                }
                else if (!etregistartionUserName.getText().toString().matches(".*[a-z].*"))
                {
                    etregistartionUserName.setError("Username Must Contain 1 Lower");
                }
                else if (!etregistartionUserName.getText().toString().matches(".*[@#$%^&+=!].*"))
                {
                    etregistartionUserName.setError("Username Must Contain 1 Special Symbol");
                }
                else if (etRegistartionPassword.getText().toString().length() < 8)
                {
                    etRegistartionPassword.setError("Please Enter PassWord  More Than 8 ");
                }
                else if (!etRegistartionPassword.getText().toString().matches(".*[A-Z].*"))
                {
                    etRegistartionPassword.setError("Password Must Contain 1 UpperCase");
                }
                else if (!etRegistartionPassword.getText().toString().matches(".*[a-z].*"))
                {
                    etRegistartionPassword.setError("Password Must Contain 1 Lower");
                }
                else if (!etRegistartionPassword.getText().toString().matches(".*[@#$%^&+=!].*"))
                {
                    etRegistartionPassword.setError("Password Must Contain 1 Special Symbol");
                }
                else if (!etRegistartionConfirmPassword.getText().toString().equals(etRegistartionPassword.getText().toString()))
                {
                    etRegistartionConfirmPassword.setError("Password And Confirm Password Are Not Same");
                } else
                {
//                    Toast.makeText(ResgistrationActivity.this, "Registration Successfully", Toast.LENGTH_SHORT).show();
//                    Intent intent = new Intent(ResgistrationActivity.this, HomeActivity.class);
//                    startActivity(intent);
                    progressDialog = new ProgressDialog(ResgistrationActivity.this);
                    progressDialog.setTitle("Registration");
                    progressDialog.setMessage("Please Wait");
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.show();
                    registerUser();
                }
            }
        });
    }

    private void registerUser()
    {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("name",etregistartionName.getText().toString());
        params.put("emailid", etregistrationEmailId.getText().toString());
        params.put("mobileno", etregistartionphoneNumber.getText().toString());
        params.put("username", etregistartionUserName.getText().toString());
        params.put("password", etRegistartionPassword.getText().toString());

        client.post(Urls.registerusertablinteriors, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                super.onSuccess(statusCode, headers, response);
                if (progressDialog != null && progressDialog.isShowing())
                {
                    progressDialog.dismiss();
                }
                try
                {
                    String message = response.getString("message");
                    String status = response.getString("success");
                    if (Objects.equals(status, "1"))
                    {
                        Toast.makeText(ResgistrationActivity.this, "Registration Successfully Done", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(ResgistrationActivity.this, HomeActivity.class);
                        startActivity(i);
                        finish();
                    } else
                    {
                        Toast.makeText(ResgistrationActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                }
                catch (JSONException e)
                {
                    Toast.makeText(ResgistrationActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
            {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                if (progressDialog != null && progressDialog.isShowing())
                {
                    progressDialog.dismiss();
                }
                String errorMessage = (errorResponse != null) ? errorResponse.toString() : throwable.getMessage();
                Toast.makeText(ResgistrationActivity.this, "Error: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}


//    @SuppressLint("GestureBackNavigation")
//    @Override
//    public void onBackPressed()
//    {
//        super.onBackPressed();
//        Intent intent = new Intent(ResgistrationActivity.this, LoginActivity.class);
//        startActivity(intent);
//    }

