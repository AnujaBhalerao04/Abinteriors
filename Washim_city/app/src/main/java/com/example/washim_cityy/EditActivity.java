package com.example.washim_cityy;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.washim_cityy.Comman.Urls;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class EditActivity extends AppCompatActivity {
    EditText etEditName, etEditEmailid, etEditMobileNo, etEditUsername, etEditPassword;
    Button btnRegistrationreRegistration, btnRegistrationreDeleteAccount;
    ImageView ivEditProfilePhoto, ivEditProfileQRCode;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    ProgressDialog progressDialog;
    TextView tvEditLougot;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        tvEditLougot = findViewById(R.id.tvEditLougot);
        ivEditProfilePhoto = findViewById(R.id.ivEditProfilePhoto);
        etEditName = findViewById(R.id.etEditName);
        btnRegistrationreRegistration = findViewById(R.id.btnRegistrationreRegistration);
        btnRegistrationreDeleteAccount = findViewById(R.id.btnRegistrationreDeleteAccount);
        etEditEmailid = findViewById(R.id.etEditEmailid);
        etEditMobileNo = findViewById(R.id.etEditMobileNo);
        ivEditProfileQRCode = findViewById(R.id.ivEditProfileQRCode);
        etEditUsername = findViewById(R.id.etEditUsername);
        etEditPassword = findViewById(R.id.etEditPassword);

        preferences = PreferenceManager.getDefaultSharedPreferences(EditActivity.this);
        editor = preferences.edit();



        tvEditLougot.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                AlertDialog.Builder ad = new AlertDialog.Builder(EditActivity.this);
                ad.setTitle("Logout");
                ad.setMessage("Are You Sure You Want To Logout?");
                ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                ad.setNegativeButton("Logout", new DialogInterface.OnClickListener()
                {
                    @Override
                    public void onClick(DialogInterface dialog, int which)
                    {
                        Intent i = new Intent(EditActivity.this, LoginActivity.class);
                        editor.putBoolean("isLogin", false).commit();
                        editor.clear();
                        editor.apply();
                        startActivity(i);
                        finishAffinity();
                    }
                });
                ad.show();
            }
        });

        btnRegistrationreDeleteAccount.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                AlertDialog.Builder builder = new AlertDialog.Builder(EditActivity.this);
                builder.setTitle("Delete Account");
                builder.setMessage("Are you sure you want to delete your account?");

                builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        progressDialog = new ProgressDialog(EditActivity.this);
                        progressDialog.setTitle("Delete Account");
                        progressDialog.setMessage("Please Wait...");
                        progressDialog.setCanceledOnTouchOutside(false);
                        progressDialog.show();
                        deleteAccount();

                    }
                });

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builder.show();


            }
        });


        try
        {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.encodeBitmap(
                    preferences.getString("username", ""), BarcodeFormat.QR_CODE, 120, 120);
            ivEditProfileQRCode.setImageBitmap(bitmap);

        }
        catch (WriterException e) {
            throw new RuntimeException(e);
        }

    }



    private void deleteAccount()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("username", preferences.getString("username", ""));

        client.post(Urls.deleteAccount, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                super.onSuccess(statusCode, headers, response);

                try
                {
                    if (progressDialog != null && progressDialog.isShowing()) {
                        progressDialog.dismiss();
                    }
                    String status = response.getString("success");
                    String  message = response.getString("message");

                    if (status.equals("1"))
                    {
                        Toast.makeText(EditActivity.this, message, Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(EditActivity.this, LoginActivity.class);
                        editor.putBoolean("isLogin", false).commit();
                        startActivity(i);
                        finish();

                    }
                    else
                    {
                        Toast.makeText(EditActivity.this, message, Toast.LENGTH_SHORT).show();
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
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                Toast.makeText(EditActivity.this, "Server Error", Toast.LENGTH_SHORT).show();
            }

        });
    }





    @Override
    protected void onStart() {
        super.onStart();
        progressDialog = new ProgressDialog(EditActivity.this);
        progressDialog.setTitle("My Edit Profile");
        progressDialog.setMessage("Please Wait");
        progressDialog.show();
        getMyDetails();
    }

    private void getMyDetails() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("username", preferences.getString("username", ""));

        client.post(Urls.getMyDetailsApl, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                try {
                    JSONArray jsonArray = response.getJSONArray("getMyDetails");
                    for (int i = 0; i < jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String strName = jsonObject.getString("name");
                        String strmobile = jsonObject.getString("mobileno");
                        String stremailid = jsonObject.getString("emailid");
                        String strUsername = jsonObject.getString("username");
                        String strPassword = jsonObject.getString("password");

                        etEditName.setText(strName);
                        etEditMobileNo.setText(strmobile);
                        etEditEmailid.setText(stremailid);
                        etEditUsername.setText(strUsername);
                        etEditPassword.setText(strPassword);
                    }
                } catch (JSONException e) {
                    Toast.makeText(EditActivity.this, "Error parsing details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                Toast.makeText(EditActivity.this, "Server Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
