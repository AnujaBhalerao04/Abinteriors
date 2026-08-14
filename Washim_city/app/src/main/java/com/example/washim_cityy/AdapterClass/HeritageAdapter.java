package com.example.washim_cityy.AdapterClass;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.washim_cityy.R;
import com.example.washim_cityy.pojo.Heritage;

import java.util.List;

public class HeritageAdapter extends BaseAdapter
{
    List<Heritage> heritages;
    Activity activity;

    public HeritageAdapter(Activity activity, List<Heritage> heritages)
    {
        this.heritages = heritages;
        this.activity = activity;
    }

    @Override
    public int getCount() {
        return heritages.size();
    }

    @Override
    public Object getItem(int position)
    {
        return heritages.get(position);
    }

    @Override
    public long getItemId(int position) {

        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent)
    {
        final ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null)
        {
            holder = new ViewHolder();
            view = inflater.inflate(R.layout.allheritagelist, null);

            holder.ivAllHeritageImage = view.findViewById(R.id.ivAllHeritageImage);
            holder.tvAllHeritageName = view.findViewById(R.id.tvAllHeritageName);
            holder.tvAllHeritagedescription = view.findViewById(R.id.tvAllHeritagedescription);
            holder.tvAllHeritagelocation = view.findViewById(R.id.tvAllHeritagelocation);

            view.setTag(holder);
        }
        else
        {
            holder = (ViewHolder) view.getTag();
        }
        final Heritage obj = heritages.get(position);
        
        // You can use a library like Glide or Picasso to load images from URL (obj.getImage())
        // For now, using a placeholder profile drawable

        holder.ivAllHeritageImage.setImageResource(R.drawable.profile);
        holder.tvAllHeritageName.setText(obj.getName());
        holder.tvAllHeritagedescription.setText(obj.getDescription());
        holder.tvAllHeritagelocation.setText(obj.getLocation());

        Glide.with(activity).load("http://10.64.150.189:80/washimcityApl/images/" + obj.getImage())
                .into(holder.ivAllHeritageImage);

        return view;
    }

    class ViewHolder {
        ImageView ivAllHeritageImage;
        TextView tvAllHeritageName, tvAllHeritagedescription, tvAllHeritagelocation;
    }
}
