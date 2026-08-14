package com.example.washim_cityy.Fragment;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import com.example.washim_cityy.R;
import java.util.ArrayList;
public class NewsFragment extends Fragment
{
    VideoView videoView;
    ListView listView;
    String[]videoNames= {
                    "Video One",
                    "Video Two",
                     "Video Three",
                     "Video Four",
                      "Video Five",
                       "Video Six",
                       "Video Seven",
    };
    int[] videoFiles={
            R.raw.video1,
            R.raw.video2,
            R.raw.video3,
            R.raw.video4,
            R.raw.video5,
            R.raw.video6,
            R.raw.video7,
            R.raw.video8
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        View view= inflater.inflate(R.layout.fragment_news, container, false);

        videoView=view.findViewById(R.id.vvNewsVideo1);
        listView=view.findViewById(R.id.lvNewsList);

        MediaController mediaController=new MediaController(getActivity());
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getActivity(),android.R.layout.
                simple_list_item_1,videoNames);
        listView.setAdapter(adapter);

        playVideo(0);

      listView.setOnItemClickListener(new AdapterView.OnItemClickListener()
      {
          @Override
          public void onItemClick(AdapterView<?> parent, View view, int position, long id)
          {
              playVideo(position);
              Toast.makeText(getContext(),"playing :- "+videoNames[position],Toast.LENGTH_SHORT).show();
          }
      });
      Toast.makeText(getActivity(), "News Fragment Open", Toast.LENGTH_SHORT).show();
        return view;
    }
    private void playVideo(int position)
    {
        String videoPath= "android.resource://"+getActivity().getPackageName()+"/"+videoFiles[position];
             videoView.setVideoURI(Uri.parse(videoPath));
             videoView.requestFocus();
             videoView.start();
    }
}