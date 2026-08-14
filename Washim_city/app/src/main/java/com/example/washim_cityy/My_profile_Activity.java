package com.example.washim_cityy;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.washim_cityy.Comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

import cz.msebera.android.httpclient.Header;

public class My_profile_Activity extends AppCompatActivity
{
    EditText  etProfileName,etProfilePassword;
    TextView tvEditProfile;
     Button btnProfileButton;
     ProgressDialog progressDialog;
     SharedPreferences preferences;
     SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);

        preferences =PreferenceManager.getDefaultSharedPreferences(My_profile_Activity.this);
        editor = preferences.edit();

        setTitle("MY Profile");
         Toast.makeText(My_profile_Activity.this, "My Profile  Selected", Toast.LENGTH_SHORT).show();

        etProfileName = findViewById(R.id.etProfileName);
        etProfilePassword = findViewById(R.id.etProfilePassword);
        btnProfileButton = findViewById(R.id.btnProfileButton);
        tvEditProfile = findViewById(R.id.tvEditProfile);
        tvEditProfile.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i = new Intent(My_profile_Activity.this,EditActivity.class);
                startActivity(i);
                Toast.makeText(My_profile_Activity.this,"Edit Profile  Selected",Toast.LENGTH_SHORT).show();

            }
        });
    }


    @Override
    protected void onStart()
    {
        super.onStart();
        progressDialog=new ProgressDialog(My_profile_Activity.this);
        progressDialog.setTitle("My Profile");
        progressDialog.setMessage("Please Wait");
        progressDialog.setCanceledOnTouchOutside(true);
        progressDialog.show();

        getMyDetails();

    }

    private void getMyDetails()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", preferences.getString("username",""));

        client.post(Urls.getMyDetailsApl, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                super.onSuccess(statusCode, headers, response);
                progressDialog.dismiss();

                try
                {
                    JSONArray jsonArray = response.getJSONArray("getMyDetails");

                    for (int i=0; i<jsonArray.length();i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String strUsername = jsonObject.getString("username");
                        String strPassword = jsonObject.getString("password");

                        etProfileName.setText(strUsername);
                        etProfilePassword.setText(strPassword);
                    }


                } catch (JSONException e)
                {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
            {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                progressDialog.dismiss();
                Toast.makeText(My_profile_Activity.this, "Server Error: ", Toast.LENGTH_SHORT).show();
            }
        });
    }

}