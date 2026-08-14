package com.example.washim_cityy.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.washim_cityy.R;
public class ScreahFragment extends Fragment
{
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)
    {
        View view= inflater.inflate(R.layout.fragment_screah, container, false);
        Toast.makeText(getActivity(), "Screah Fragment Open", Toast.LENGTH_SHORT).show();
        return view ;
    }
}