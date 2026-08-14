package com.example.washim_cityy;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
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

public class ForgetPasswordActivity extends AppCompatActivity
{
    EditText etFogertPasswordUsername, etNewFogertpassword, etConirnForgertpassword;
    Button btnForgetPassword;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgetpassword);

        etFogertPasswordUsername = findViewById(R.id.etFogertPasswordUsername);
        etNewFogertpassword = findViewById(R.id.etNewFogertpassword);
        etConirnForgertpassword = findViewById(R.id.etConirnForgertpassword);
        btnForgetPassword = findViewById(R.id.btnForgetPassword);

        btnForgetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etFogertPasswordUsername.getText().toString().isEmpty()) {
                    etFogertPasswordUsername.setError(" Please Enter user Username");
                } else if (etFogertPasswordUsername.getText().toString().length() < 8) {
                    etFogertPasswordUsername.setError("username must be greater than 8 character");
                } else if (etNewFogertpassword.getText().toString().isEmpty()) {
                    etNewFogertpassword.setError(" Please Enter user Password");
                } else if (etNewFogertpassword.getText().toString().length() < 8) {
                    etNewFogertpassword.setError("password must be greater than 8 character");
                } else if (!etNewFogertpassword.getText().toString().equals(etConirnForgertpassword.getText().toString())) {
                    etConirnForgertpassword.setError(" confirm and password are not match");

                } else {
                    progressDialog=new ProgressDialog(ForgetPasswordActivity.this);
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

                params.put("username", etFogertPasswordUsername.getText().toString());
                params.put("newpassword", etNewFogertpassword.getText().toString());

                client.post(Urls.passwordApl, params, new JsonHttpResponseHandler()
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

                            if(status.equals("1"))
                            {
                                Toast.makeText(ForgetPasswordActivity.this, "Forget Password Successfully Done", Toast.LENGTH_SHORT).show();
                                Intent i = new Intent(ForgetPasswordActivity.this, LoginActivity.class);
                                startActivity(i);
                            }
                            else
                            {
                                Toast.makeText(ForgetPasswordActivity.this, message, Toast.LENGTH_SHORT).show();
                            }
                        }
                        catch (JSONException e)
                        {
                            Toast.makeText(ForgetPasswordActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }

                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
                    {
                        super.onFailure(statusCode, headers, throwable, errorResponse);
                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                        Toast.makeText(ForgetPasswordActivity.this, "Forget Password  Failed", Toast.LENGTH_SHORT).show();

                    }
                });
            }
        }
