package com.example.abinteriorsdesign;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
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

public class LoginActivity extends AppCompatActivity {

    EditText etUserName, etpassword;
    CheckBox cbLoginShowHidePassword;
    Button btnLoginLogin;
    ProgressDialog progressDialog;
    TextView tvLoginSignUp, tvLoginForgetPassword;
    LottieAnimationView lottieAnimationView;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        etUserName = findViewById(R.id.etUsername);
        etpassword = findViewById(R.id.etpassword);
        cbLoginShowHidePassword = findViewById(R.id.cbLoginShowHidePassword);
        btnLoginLogin = findViewById(R.id.btnLoginLogin);
        tvLoginSignUp = findViewById(R.id.tvLoginSignUp);
        tvLoginForgetPassword = findViewById(R.id.tvLoginForgetPassword);
        lottieAnimationView = findViewById(R.id.lottieAnimationView);


        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        if(preferences.getBoolean("isLogin",false))
        {
            Intent intent = new  Intent(LoginActivity.this,HomeActivity.class);
            startActivity(intent);
            finish();
        }
        tvLoginForgetPassword.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
                startActivity(intent);
            }
        });

        cbLoginShowHidePassword.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    etpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    etpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                // Keep cursor at the end
                etpassword.setSelection(etpassword.getText().length());
            }
        });

        btnLoginLogin.setOnClickListener(new View.OnClickListener()

    {
        @Override
        public void onClick (View v)
        {
        String username = etUserName.getText().toString().trim();
        String password = etpassword.getText().toString().trim();

        if (username.isEmpty())
        {
            etUserName.setError("Please Enter Username");
        } else if (password.isEmpty())
        {
            etpassword.setError("Please Enter Password");
        }
        else if (password.length() < 8)
        {
            etpassword.setError("Password must be at least 8 characters");
        }
        else if (!password.matches(".*[A-Z].*") ||
                !password.matches(".*[a-z].*") ||
                !password.matches(".*[0-9].*") ||
                !password.matches(".*[@#$%^&+=!].*")) {
            etpassword.setError("Password must contain Uppercase, Lowercase, Number and Special Symbol");
        }
        else
         {
//                    Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
//                    Intent i = new Intent(LoginActivity.this, HomeActivity.class);
//                   startActivity(i);
//                     finish(); // Close LoginActivity after successful login
             progressDialog = new ProgressDialog(LoginActivity.this);
             progressDialog.setTitle("Login");
             progressDialog.setMessage("Please Wait");
             progressDialog.setCanceledOnTouchOutside(true);
             progressDialog.show();

             loginUser();
        }
    }
    });


    tvLoginSignUp.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v)
        {
            Intent i = new Intent(LoginActivity.this, ResgistrationActivity.class);
            startActivity(i);
        }
    });

        Toast.makeText(LoginActivity.this, "Welcome To Login Page", Toast.LENGTH_SHORT).show();
}

    private void loginUser()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", etUserName.getText().toString());
        params.put("password", etpassword.getText().toString());

        client.post(Urls.login, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {super.onSuccess(statusCode, headers, response);

                if(progressDialog != null)
                {
                    progressDialog.dismiss();
                }
                try
                {
                    String message = response.getString("message");
                    String status = response.getString("success");

                    if (status.equals("1"))
                    {
                        Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(LoginActivity.this, HomeActivity.class);
                        editor.putString("username",etUserName.getText().toString()).commit();
                        editor.putBoolean("isLogin",true).commit();
                        startActivity(i);
                        finishAffinity();
                    }
                    else
                    {
                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                }
                catch (JSONException e)
                {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
            {
                super.onFailure(statusCode, headers, throwable, errorResponse);

                if(progressDialog != null)
                {
                    progressDialog.dismiss();
                }
                String errorMessage = (errorResponse != null) ? errorResponse.toString() : throwable.getMessage();
                Toast.makeText(LoginActivity.this, "Error: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }

}



