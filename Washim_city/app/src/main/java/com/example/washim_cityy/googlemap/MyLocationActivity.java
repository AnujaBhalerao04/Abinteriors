package com.example.washim_cityy.googlemap;
import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.example.washim_cityy.R;
import com.example.washim_cityy.databinding.ActivityMyLocationBinding;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.model.MarkerOptions;
import java.io.IOException;
import java.util.List;
import android.view.MenuInflater;
import android.view.Menu;
import android.view.MenuItem;
public class MyLocationActivity extends AppCompatActivity  implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ActivityMyLocationBinding binding;
    LocationManager locationManager;
    public final int REQUEST_LOCATION_SERVICE_CODE = 999;
    double latitude, longitude;
    String address;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMyLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        if(ActivityCompat.checkSelfPermission(MyLocationActivity.this,Manifest.permission.ACCESS_FINE_LOCATION)
           != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(MyLocationActivity.this, new String[]
                    {Manifest.permission.ACCESS_FINE_LOCATION},REQUEST_LOCATION_SERVICE_CODE);
        }

        else if(ActivityCompat.checkSelfPermission(MyLocationActivity.this,Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(MyLocationActivity.this, new String[]
                    {Manifest.permission.ACCESS_COARSE_LOCATION},REQUEST_LOCATION_SERVICE_CODE);
        }

        if(locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 10000, 10,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);

                            try {
                                List<Address> addressList = geocoder.getFromLocation(latitude,longitude,1);
                                address = addressList.get(0).getAddressLine(0)+", "+addressList.get(0).
                                        getLocality()+addressList.get(0).getCountryName();

                                LatLng myCountryLocation = new LatLng(latitude,longitude);
                                mMap.clear();
                                mMap.addMarker(new MarkerOptions().position(myCountryLocation).title(address).
                                        icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCountryLocation,16),
                                        5000,null);
                            } catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }

        else if(locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 10000, 10,
                    new LocationListener()
                    {
                        @Override
                        public void onLocationChanged(@NonNull Location location)
                        {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();

                            Geocoder geocoder = new Geocoder(MyLocationActivity.this);

                            try
                            {
                                List<Address> addressList = geocoder.getFromLocation(latitude,longitude,1);
                                address = addressList.get(0).getAddressLine(0)+", "+addressList.get(0).
                                        getLocality()+addressList.get(0).getCountryName();

                                LatLng myCountryLocation = new LatLng(latitude,longitude);
                                mMap.clear();
                                mMap.addMarker(new MarkerOptions().position(myCountryLocation).title(address).
                                        icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE)));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCountryLocation,16),
                                        5000,null);
                            }
                            catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
            });
        }
        }

    @Override
    public void onMapReady(GoogleMap googleMap)
    {
        mMap = googleMap;
        setTitle("MyLocation");
        if (ActivityCompat.checkSelfPermission(MyLocationActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED
                || ActivityCompat.checkSelfPermission(MyLocationActivity.this, Manifest.permission.ACCESS_COARSE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED)
        {
            mMap.setMyLocationEnabled(true);
        }
        //mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        // Add a marker in Sydney and move the camera
        //LatLng MyLocation = new LatLng(20.121395, 77.140518);
        //mMap.addMarker(new MarkerOptions().position(MyLocation).title("Marker in Washim"));
        //mMap.moveCamera(CameraUpdateFactory.newLatLng(MyLocation));
        // mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(MyLocation, 16), 8000, null);
        //mMap.addCircle(new CircleOptions()
        //  .center(MyLocation).fillColor(Color.parseColor("#4D4CAF50"))
        //      .strokeColor(Color.parseColor("#1A4CAF50"))
        //  .radius(150));
        //mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        //LatLng BalajiMandir = new LatLng(20.105095198106017, 77.12957292787064);
        // mMap.addPolyline(new PolylineOptions()
        // .add(MyLocation,BalajiMandir).color(Color.BLUE).width(5));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.map_type, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if (item.getItemId() == R.id.menuTypeNormal)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        }
        else if (item.getItemId() == R.id.menuTypeSatllite)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        }
        else if (item.getItemId() == R.id.menuTypeTerrian)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
        }
        else if (item.getItemId() == R.id.menuTypeHybrid)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
        }
        else if (item.getItemId() == R.id.menuTypeNone)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
        }
        return true;
    }
}

