package com.example.washim_cityy;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class EntetainmentActivity extends AppCompatActivity {
    TextView tvEntetanimentSong,tvEntetanimentStartTime,tvEntetanimentEndTime,tvMajboor,
            tvKitab,tvTere,tvKabhi,tvMeri,tvBairan,tvDeewaniyal,tvSheesha,tvSuniyan,tvRanijan,tvSahiba;

    ImageView ivEntetanimentCoverPage,ibPervious,ibBackword,ibPlay,ibForword,ibNext,ivShuffle,ivRepeat;
    SeekBar sbEntetanimentSongProgress;
    MediaPlayer mediaPlayer;

    private static int currentIndex=0;
    private static int  sTime=0,tTime=0,oTime,fTime=5000,bTime=5000;


    boolean isShuffle= false;
    boolean isRepeat= false;

    Handler handler=new Handler();


    private final int[]songs=
            {
                    R.raw.gahersong,
                    R.raw.majboor,
                    R.raw.kitab,
                    R.raw.tere_iske_main,
                    R.raw.kadhi_main_kabhi_tum,
                    R.raw.meri_zindagi_hai_tu,
                    R.raw.bairan,
                    R.raw.deewaniyat,
                    R.raw.sheesha,
                    R.raw.suniyan_suniyan,
                    R.raw.ranija,
                    R.raw.sahiba,
    };
    private final String[]songNames=
            {
            "Gehra Hua ",
            "Majboor",
            "Kitab",
            "Tere Iske Mein",
            "Kabhi Main Kabhi Tum",
            "Meri Zindagi Hai Tu",
            "Bairan",
            "Deewaniyat",
            "Sheesha",
            "Suniyan Suniyan",
            "Ranijan",
            "Sahiba"
             };
    private final int[] songImages=
            {
            R.drawable.gehrahua,
            R.drawable.a1,
            R.drawable.a2,
            R.drawable.a3,
            R.drawable.a4,
            R.drawable.a5,
            R.drawable.a6,
            R.drawable.a7,
            R.drawable.a8,
            R.drawable.a9,
            R.drawable.a10,
            R.drawable.a11

    };


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_entetainment);
          tvEntetanimentSong=findViewById(R.id.tvEntetanimentSong);
         tvEntetanimentStartTime=findViewById(R.id.tvEntetanimentStartTime);
         tvEntetanimentEndTime=findViewById(R.id.tvEntetanimentEndTime);
         ivEntetanimentCoverPage=findViewById(R.id.ivEntetanimentCoverPage);
         sbEntetanimentSongProgress=findViewById(R.id.sbEntetanimentSongProgress);
           ibPervious=findViewById(R.id.ibPervious);
           ibBackword=findViewById(R.id.ibBackword);
        ibPlay=findViewById(R.id.ibPlay);
        ibForword=findViewById(R.id.ibForword);
        ibNext=findViewById(R.id.ibNext);

        ivRepeat=findViewById(R.id.ivRepeat);
        ivShuffle=findViewById(R.id.ivShuffle);


        tvMajboor=findViewById(R.id.tvMajboor);
        tvKitab=findViewById(R.id.tvKitab);
        tvTere=findViewById(R.id.tvTere);
        tvKabhi=findViewById(R.id.tvKabhi);
        tvMeri=findViewById(R.id.tvMeri);
        tvBairan=findViewById(R.id.tvBairan);
        tvDeewaniyal=findViewById(R.id.tvDeewaniyal);
        tvSheesha=findViewById(R.id.tvSheesha);
        tvSuniyan=findViewById(R.id.tvSuniyan);
        tvRanijan=findViewById(R.id.tvRanijan);
        tvSahiba=findViewById(R.id.tvSahiba);



        loadSong();


        ibPlay.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                if (mediaPlayer.isPlaying())
                {
                    mediaPlayer.pause();
                    ibPlay.setImageResource(R.drawable.playicon);
                }
                else
                {
                    mediaPlayer.start();
                    ibPlay.setImageResource(R.drawable.pauseicon);
                    handler.post(updateProgress);
                }
            }
        });

        ibNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex++;
                if (currentIndex >=songs.length)
                {
                    currentIndex=0;
                }
                loadSong();
            }
        });

        ibPervious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {

                currentIndex--;
                if (currentIndex <=0)
                {
                    currentIndex =songs.length-1;
                }
                loadSong();

            }
        });
        ibBackword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                int Position=mediaPlayer.getCurrentPosition()-5000;
                if (Position>0)
                {
                    mediaPlayer.seekTo(Position);
                }
                else
                {
                    Toast.makeText(EntetainmentActivity.this,"Song Cannot jump Backend",Toast.LENGTH_SHORT).show();
                }
            }
        });
        ibForword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int Position = mediaPlayer.getCurrentPosition() + 5000;
                if (Position < mediaPlayer.getDuration())
                {
                    mediaPlayer.seekTo(Position);
                }
                else
                {
                    Toast.makeText(EntetainmentActivity.this,"Song Cannot jump Forword",Toast.LENGTH_SHORT).show();
                }
            }
        });

        sbEntetanimentSongProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser)
            {
            if (fromUser)
            {
                mediaPlayer.seekTo(progress);
            }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        tvEntetanimentSong.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                playSong(0);
            }
        });
        tvMajboor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSong(1);
            }
        });
        tvKitab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(2);
            }
        });
        tvTere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(3);
            }
        });
        tvKabhi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(4);
            }
        });
        tvMeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(5);
            }
        });

        tvBairan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(6);
            }
        });
        tvDeewaniyal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(7);
            }
        });
        tvSheesha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(8);
            }
        });
        tvSuniyan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(9);
            }
        });
        tvRanijan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(10);
            }
        });
        tvSahiba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                playSong(11);
            }
        });
        ivRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                isRepeat =! isRepeat;
                if(isRepeat)
                {
                    isShuffle =false;
                    Toast.makeText(EntetainmentActivity.this,"Repeat ON",Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(EntetainmentActivity.this,"Repeat OFF",Toast.LENGTH_SHORT).show();
                }
            }

        });
        ivShuffle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                isShuffle =! isShuffle;

                if(isShuffle)
                {
                    isRepeat =false;
                    Toast.makeText(EntetainmentActivity.this,"Shuffle ON",Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(EntetainmentActivity.this,"Shuffle OFF",Toast.LENGTH_SHORT).show();
                }

            }
        });



    }


    private void loadSong()
    {
        if (mediaPlayer!=null)
        {
            if(mediaPlayer.isPlaying())
            {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
        }

        mediaPlayer=MediaPlayer.create(EntetainmentActivity.this,songs[currentIndex]);
        tvEntetanimentSong.setText(songNames[currentIndex]);
        ivEntetanimentCoverPage.setImageResource(songImages[currentIndex]);
        sbEntetanimentSongProgress.setMax(mediaPlayer.getDuration());

        tvEntetanimentStartTime.setText("0.00");
        tvEntetanimentEndTime.setText(formetTime(mediaPlayer.getDuration()));

        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp)
            {
                if(isRepeat)
                {
                    playSong(currentIndex);
                }
                else if(isShuffle)
                {
                    currentIndex =(int)(Math.random() * songs.length);
                    playSong(currentIndex);
                }
                else
                {
                    currentIndex++;


                    if(currentIndex >= songs.length)
                    {
                        currentIndex =0;
                    }

                    playSong(currentIndex);
                }
            }

        });
    }

    private String formetTime(int time)
    {

        int minute=(time/1000) / 60;
        int second=(time/1000) % 60;

        return minute +":"+String.format("%02d",second);

    }
    private final Runnable updateProgress=new Runnable()
    {
        @Override
        public void run()
        {
            int current =mediaPlayer.getCurrentPosition();

            sbEntetanimentSongProgress.setProgress(current);
            tvEntetanimentStartTime.setText(formetTime(current));

            handler.postDelayed(this,1000);
        }
    };
    @Override
    protected void onDestroy()
    {
        super.onDestroy();
        if (mediaPlayer!=null)
        {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    private void playSong(int i)
    {
        currentIndex = i;
        loadSong();

        mediaPlayer.start();
        ibPlay.setImageResource(R.drawable.pauseicon);

        handler.removeCallbacks(updateProgress);
        handler.post(updateProgress);
    }
}