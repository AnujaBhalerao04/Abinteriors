package com.example.abinteriorsdesign;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.abinteriorsdesign.Fragment.BookFragment;
import com.example.abinteriorsdesign.Fragment.GalleryFragment;
import com.example.abinteriorsdesign.Fragment.HomeFragment;
import com.example.abinteriorsdesign.Fragment.MyProfileFragment;
import com.example.abinteriorsdesign.Fragment.NotificationFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity implements NavigationBarView.OnItemSelectedListener {

    ImageView imgMenu, imgNotification;
    FrameLayout homeFrameLayout;
    BottomNavigationView homeBottomNev;
     SharedPreferences preferences;
     SharedPreferences.Editor editor;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        boolean isFirstTime = preferences.getBoolean("isFirstTime",true);
        if(isFirstTime)
        {
            welcome();
        }



        imgMenu = findViewById(R.id.imgMenu);
        imgNotification = findViewById(R.id.imgNotification);
        homeFrameLayout = findViewById(R.id.homeFrameLayout);
        homeBottomNev = findViewById(R.id.homeBottomNev);



        // Use the modern listener
        homeBottomNev.setOnItemSelectedListener(this);

        // Load default fragment
        if (savedInstanceState == null)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, homeFragment).commit();
            homeBottomNev.setSelectedItemId(R.id.nav_home);
        }

        imgMenu.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) 
            {

                Toast.makeText(HomeActivity.this, "Menu Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        imgNotification.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,notificationFragment).commit();
                setTitle("Notification");
                Toast.makeText(HomeActivity.this, "Notifications Clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
    @Override
    protected void onStart()
    {
        super.onStart();
        welcome();
    }


    private void welcome()
    {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("AB Interiors Design");
        ad.setMessage("Welcome To AB Interiors Design App");

        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {

                dialog.cancel();
            }
        }).show().create();

        editor.putBoolean("isFirstTime",false).commit();

    }

    HomeFragment homeFragment= new HomeFragment();
    GalleryFragment galleryFragment =new GalleryFragment();
    BookFragment searchFragment = new BookFragment();
    NotificationFragment notificationFragment = new NotificationFragment();
    MyProfileFragment myProfileFragment = new MyProfileFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem)
    {
        if(menuItem.getItemId()==R.id.nav_home)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,homeFragment).commit();
            setTitle("Home");
        }
        else if(menuItem.getItemId()==R.id.nav_gallery)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,galleryFragment).commit();
            setTitle("Gallery");

        }
        else if(menuItem.getItemId()==R.id.nav_book)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,searchFragment).commit();
            setTitle("Book");

        }
        else if(menuItem.getItemId()==R.id.nav_notification)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,notificationFragment).commit();
            setTitle("Notification");

        }
        else if(menuItem.getItemId()==R.id.nav_profile)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,myProfileFragment).commit();
            setTitle("My Profile");

        }
        return true;
    }
}
