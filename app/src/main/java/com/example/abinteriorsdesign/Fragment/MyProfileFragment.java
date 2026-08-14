package com.example.abinteriorsdesign.Fragment;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.abinteriorsdesign.LoginActivity;
import com.example.abinteriorsdesign.R;
import com.example.abinteriorsdesign.comman.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MyProfileFragment extends Fragment {
    ImageView ivProfile;
    EditText etProfileName, etProfileEmail, etProfileMoblie, etProfileUsername, etProfilePassword;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    ProgressDialog progressDialog;
    Button btnLogout, btnEditProfile;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {

        View view = inflater.inflate(R.layout.fragment_my_profile, container, false);

        etProfileName = view.findViewById(R.id.etProfileName);
        etProfileEmail = view.findViewById(R.id.etProfileEmail);
        etProfileMoblie = view.findViewById(R.id.etProfileMoblie);
        etProfileUsername = view.findViewById(R.id.etProfileUsername);
        etProfilePassword = view.findViewById(R.id.etProfilePassword);
        ivProfile = view.findViewById(R.id.ivProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);

        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();

        btnEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.homeFrameLayout, new EditFragment())
                            .addToBackStack(null)
                            .commit();
                }
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder ad = new AlertDialog.Builder(getActivity());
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
                        Intent i = new Intent(getActivity(), LoginActivity.class);
                        editor.putBoolean("isLogin", false).commit();
                        editor.clear().commit();
                        startActivity(i);
                        if (getActivity() != null) {
                            getActivity().finish();
                        }
                    }
                });
                ad.show();
            }
        });

        return view;
    }

    @Override
    public void onStart()
    {
        super.onStart();
        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("My Profile");
        progressDialog.setMessage("Please Wait");
        progressDialog.setCanceledOnTouchOutside(true);
        progressDialog.show();
        getMyDetails();
    }

    private void getMyDetails() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", preferences.getString("username", ""));

        client.post(Urls.getMyDetailsApl, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                super.onSuccess(statusCode, headers, response);

                    progressDialog.dismiss();


                try {
                    JSONArray jsonArray = response.getJSONArray("getMyDetails");

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String strName = jsonObject.getString("name");
                        String stremailid = jsonObject.getString("emailid");
                        String strmobile = jsonObject.getString("mobileno");
                        String strUsername = jsonObject.getString("username");
                        String strPassword = jsonObject.getString("password");


                        etProfileName.setText(strName);
                        etProfileMoblie.setText(strmobile);
                        etProfileEmail.setText(stremailid);
                        etProfileUsername.setText(strUsername);
                        etProfilePassword.setText(strPassword);
                        Toast.makeText(getActivity(), response.toString(), Toast.LENGTH_LONG).show();
                    }


                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse)
            {
                super.onFailure(statusCode, headers, throwable, errorResponse);

                    progressDialog.dismiss();
                Toast.makeText(getActivity(), "Error : " + throwable.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
