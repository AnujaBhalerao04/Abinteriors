package com.example.washim_cityy;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;
import com.example.washim_cityy.Comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

import cz.msebera.android.httpclient.Header;

public class LoginActivity extends AppCompatActivity
{
    LottieAnimationView lottieAnimationView;
    EditText etUserName, etpassword;
    CheckBox cbLoginShowHidePassword;
    Button btnLoginLogin;
    TextView tvLoginNewUser, tvForgetPassword;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    AlertDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences = PreferenceManager.getDefaultSharedPreferences(LoginActivity.this);
        editor = preferences.edit();
        if (preferences.getBoolean("isLogin", false))
        {
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finishAffinity();
        }

        lottieAnimationView = findViewById(R.id.lottieAnimationView);
        etUserName = findViewById(R.id.etUsername);
        etpassword = findViewById(R.id.etpassword);
        btnLoginLogin = findViewById(R.id.btnLoginLogin);
        cbLoginShowHidePassword = findViewById(R.id.cbLoginShoeHidePassword);
        tvLoginNewUser = findViewById(R.id.tvLoginNewUser);
        tvForgetPassword = findViewById(R.id.tvForgetPassword);

        tvForgetPassword.setOnClickListener(v ->
        {
            Intent i = new Intent(LoginActivity.this, ForgetPasswordActivity.class);
            startActivity(i);
        });

        cbLoginShowHidePassword.setOnCheckedChangeListener((buttonView, isChecked) ->
        {
            if (isChecked)
            {
                etpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else
            {
                etpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        });

        btnLoginLogin.setOnClickListener(v -> {
            if (etUserName.getText().toString().isEmpty()) {
                etUserName.setError(" Please Enter user Username");
            } else if (etUserName.getText().toString().length() < 8) {
                etUserName.setError("username must be greater than 8 character");
            } else if (etpassword.getText().toString().isEmpty()) {
                etpassword.setError(" Please Enter user Password");
            } else if (etpassword.getText().toString().length() < 8) {
                etpassword.setError("password must be greater than 8 character");
            } else {
                showProgressDialog("Login", "Please Wait");

                loginUser();
            }
        });

        tvLoginNewUser.setOnClickListener(v -> {
            Intent i = new Intent(LoginActivity.this, RegistrationActivity.class);
            startActivity(i);
        });

        Toast.makeText(LoginActivity.this, "Welcome To Login Page", Toast.LENGTH_SHORT).show();
    }

    private void showProgressDialog(String title, String message)
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setCancelable(false);
        progressDialog = builder.create();
        progressDialog.show();
    }

    private void loginUser()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", etUserName.getText().toString());
        params.put("password", etpassword.getText().toString());

        client.post(Urls.loginUserURL, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                try {
                    String message = response.getString("message");
                    String status = response.getString("success");

                    if (Objects.equals(status, "1"))
                    {
                        Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(LoginActivity.this, HomeActivity.class);
                        editor.putString("username",etUserName.getText().toString()).commit();
                        editor.putBoolean("isLogin", true).commit();
                        startActivity(i);
                        finishAffinity();
                    } else
                    {
                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                }
                catch (JSONException e)
                {
                    Toast.makeText(LoginActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                String errorMessage = (errorResponse != null) ? errorResponse.toString() : throwable.getMessage();
                Toast.makeText(LoginActivity.this, "Error: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
