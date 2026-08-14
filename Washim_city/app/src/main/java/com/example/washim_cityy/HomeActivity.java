package com.example.washim_cityy;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.washim_cityy.Fragment.HeritageFragment;
import com.example.washim_cityy.Fragment.HomeFragment;
import com.example.washim_cityy.Fragment.NewsFragment;
import com.example.washim_cityy.Fragment.ScreahFragment;
import com.example.washim_cityy.Fragment.ServicesFragment;
import com.example.washim_cityy.googlemap.MyLocationActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity  implements BottomNavigationView.OnNavigationItemSelectedListener{
    boolean doubleTap = false;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    FrameLayout homeFrameLayout;
    BottomNavigationView homeBottomNev;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        homeBottomNev=findViewById(R.id.homeBottomNev);
        homeBottomNev.setOnNavigationItemSelectedListener(this);
        homeBottomNev.setSelectedItemId(R.id.bottamMenuHomeHome);

        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();
        boolean isFristTime = preferences.getBoolean("isFristTime" ,true);
        if(isFristTime)
        {
            welcome();
        }
    }

    private void welcome()
    {
        AlertDialog.Builder ad= new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Washim City App");
        ad.setMessage("Welcome To Washim City App");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.cancel();
            }
        }).show().create();

        editor.putBoolean("isFristTime",false);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.home_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if (item.getItemId()==R.id.menuHomeMyProfile)
        {

            Intent i =new Intent(HomeActivity.this,My_profile_Activity.class);
            startActivity(i);
        }

        else if (item.getItemId()==R.id.menuHomeMyLocation)
        {
            Intent i =new Intent(HomeActivity.this, MyLocationActivity .class);
            startActivity(i);
        }

         else if (item.getItemId()==R.id.menuHomeSetting)
        {
            Intent i =new Intent(HomeActivity.this,SettingActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeEntetainment)
        {
            Intent i =new Intent(HomeActivity.this,EntetainmentActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeContactUs)
        {
            Intent i =new Intent(HomeActivity.this, Contact_Us_Activity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeAboutUs)
        {
            Intent i =new Intent(HomeActivity.this, About_Us_Activity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeScanMe)
        {
            Intent i =new Intent(HomeActivity.this, QRCodeScannerActivity.class);
            startActivity(i);
        }
        else if(item.getItemId()==R.id.menuHomeLogout)
        {
            logout();
        }

        return true;
    }

    private void logout() {
       AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
       ad.setTitle("Logout");
       ad.setMessage("Are You Sure You Want To Logout?");
       ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
           @Override
           public void onClick(DialogInterface dialog, int which)
           {

               dialog.cancel();
           }
       });
       ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
           @Override
           public void onClick(DialogInterface dialog, int which) {
               Intent i =new Intent(HomeActivity.this,LoginActivity.class);
               editor.putBoolean("isLogin",false).commit();
               startActivity(i);
               finishAffinity();
           }
       }).show().create();
    }

    @Override
    public void onBackPressed()
    {

        if(doubleTap)
        {
            finishAffinity();
        }
        else
        {
            Toast.makeText(HomeActivity.this,"Double tap to exit app",Toast.LENGTH_SHORT).show();
            doubleTap = true;
            Handler h =new Handler();
            h.postDelayed(new Runnable() {
                @Override
                public void run()
                {
                   doubleTap =  false;
                }
            },2000);
          }
    }

    HomeFragment homeFragment= new HomeFragment();
    HeritageFragment heritageFragment =new HeritageFragment();
    ScreahFragment screahFragment = new ScreahFragment();
    NewsFragment newsFragment = new NewsFragment();
    ServicesFragment servicesFragment = new ServicesFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem)
    {
        if(menuItem.getItemId()==R.id.bottamMenuHomeHome)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,homeFragment).commit();
            setTitle("Home");
        }
         else if(menuItem.getItemId()==R.id.bottamMenuHomeHegitage)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,heritageFragment).commit();
            setTitle("Hergitag");

        }
        else if(menuItem.getItemId()==R.id.bottamMenuHomeSerach)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,screahFragment).commit();
            setTitle("Screah");

        }
        else if(menuItem.getItemId()==R.id.bottamMenuHomeNews)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,newsFragment).commit();
            setTitle("News");

        }
        else if(menuItem.getItemId()==R.id.bottamMenuHomeServices)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout,servicesFragment).commit();
            setTitle("Services");

        }
        return true;
    }
}