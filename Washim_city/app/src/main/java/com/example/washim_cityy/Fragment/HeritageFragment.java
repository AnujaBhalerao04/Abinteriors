package com.example.washim_cityy.Fragment;

import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.washim_cityy.AdapterClass.HeritageAdapter;
import com.example.washim_cityy.Comman.Urls;
import com.example.washim_cityy.My_profile_Activity;
import com.example.washim_cityy.R;
import com.example.washim_cityy.pojo.Heritage;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class HeritageFragment extends Fragment {
    ListView lvHeritageListView;
    TextView tvHeritageText;
    List<Heritage> heritages;
    HeritageAdapter heritageAdapter;
    ProgressDialog progressDialog;

    SearchView svHeritageSearch;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_heritage, container, false);

        lvHeritageListView = view.findViewById(R.id.lvHeritagelistView);
        tvHeritageText = view.findViewById(R.id.tvHeritageText);
        svHeritageSearch = view.findViewById(R.id.svHeritageSearch);

        heritages = new ArrayList<>();
        loadHeritage();

        svHeritageSearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String query)
            {
                searchHeritage(query);
                return false;
            }

            @Override
            public boolean onQueryTextSubmit(String query)
            {
                searchHeritage(query);
                return false;
            }
        });

        return view;
    }

    private void searchHeritage(String query)
    {
        List<Heritage> tempSearchHeritage = new ArrayList<>();
        tempSearchHeritage.clear();

        for (Heritage obj : heritages)
        {
            if (obj.getName().toUpperCase().contains(query.toUpperCase()))
            {
                tempSearchHeritage.add(obj);
            }
        }

        if (tempSearchHeritage.isEmpty())
        {
            tvHeritageText.setVisibility(View.VISIBLE);
            lvHeritageListView.setVisibility(View.GONE);
        }
        else
        {
            tvHeritageText.setVisibility(View.GONE);
            lvHeritageListView.setVisibility(View.VISIBLE);
            heritageAdapter = new HeritageAdapter(getActivity(), tempSearchHeritage);
            lvHeritageListView.setAdapter(heritageAdapter);
        }
    }


    private void loadHeritage() 
    {
        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Heritage");
        progressDialog.setMessage("Please Wait");
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.hritage, params, new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                if (progressDialog != null && progressDialog.isShowing())
                {
                    progressDialog.dismiss();
                }
                super.onSuccess(statusCode, headers, response);

                try
                {
                    JSONArray jsonArray = response.getJSONArray("getMyDetails");

                    for (int i = 0; i < jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String strId = jsonObject.getString("id");
                        String strName = jsonObject.getString("name");
                        String strDescription = jsonObject.getString("description");
                        String strLocation = jsonObject.getString("location");
                        String strImage = jsonObject.getString("image");

                        heritages.add(new Heritage(strId, strImage, strName, strDescription, strLocation));
                    }
                    if (getActivity() != null)
                    {
                        heritageAdapter = new HeritageAdapter(getActivity(), heritages);
                        lvHeritageListView.setAdapter(heritageAdapter);
                    }
                }
                catch (JSONException e)
                {
                    Toast.makeText(getActivity(), "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                if (progressDialog != null && progressDialog.isShowing())
                {
                    progressDialog.dismiss();
                }
                Toast.makeText(getActivity(), "Server Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
