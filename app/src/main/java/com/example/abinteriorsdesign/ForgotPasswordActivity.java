package com.example.abinteriorsdesign;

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

import com.example.abinteriorsdesign.comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ForgotPasswordActivity extends AppCompatActivity
{
    EditText etUsername, etpassword, etConfirmpassword;
    Button btnForgetPassword;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        etUsername = findViewById(R.id.etUsername);
        etpassword = findViewById(R.id.etpassword);
        etConfirmpassword = findViewById(R.id.etConfirmpassword);
        btnForgetPassword = findViewById(R.id.btnForgetPassword);

        btnForgetPassword.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (etUsername.getText().toString().isEmpty())
                {
                    etUsername.setError(" Please Enter user Username");
                }
                else if (etUsername.getText().toString().length() < 8)
                {
                    etUsername.setError("username must be greater than 8 character");
                }
                else if (etpassword.getText().toString().isEmpty())
                {
                    etpassword.setError(" Please Enter user Password");
                }
                else if (etpassword.getText().toString().length() < 8)
                {
                    etpassword.setError("password must be greater than 8 character");
                }
                else if (!etpassword.getText().toString().equals(etConfirmpassword.getText().toString()))
                {
                    etConfirmpassword.setError(" confirm and password are not match");

                } else
                {
                    progressDialog=new ProgressDialog(ForgotPasswordActivity.this);
                    progressDialog.setTitle("Forget Password");
                    progressDialog.setMessage(" Please Wait ");
                    progressDialog.show();
                    forgetpassword();
                }
            }
        });
    }

    private void forgetpassword()
    {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", etUsername.getText().toString());
        params.put("newpassword", etpassword.getText().toString());

        client.post(Urls.forget, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                super.onSuccess(statusCode, headers, response);
                    progressDialog.dismiss();
                try

                {
                    String message = response.getString("message");
                    String status = response.getString("success");

                    if(status.equals("1"))
                    {
                        Toast.makeText(ForgotPasswordActivity.this, "Forget Password Successfully Done", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                        startActivity(i);
                    }
                    else
                    {
                        Toast.makeText(ForgotPasswordActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                }
                catch (JSONException e)
                {
                    Toast.makeText(ForgotPasswordActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
            {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                    progressDialog.dismiss();
                Toast.makeText(ForgotPasswordActivity.this, "Forget Password  Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}


