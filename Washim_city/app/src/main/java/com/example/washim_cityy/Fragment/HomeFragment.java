package com.example.washim_cityy.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.washim_cityy.Bank1Activity;
import com.example.washim_cityy.BankActivity;
import com.example.washim_cityy.Bus1Activity;
import com.example.washim_cityy.Contact_Us_Activity;
import com.example.washim_cityy.Fire1Activity;
import com.example.washim_cityy.FireActivity;
import com.example.washim_cityy.HosActivity;
import com.example.washim_cityy.Polies1Activity;
import com.example.washim_cityy.PoliesActivity;
import com.example.washim_cityy.Pump1Activity;
import com.example.washim_cityy.PumpActivity;
import com.example.washim_cityy.R;
import com.example.washim_cityy.ReynoldMemorialHospitalActivity;
import com.example.washim_cityy.SchoolActivity;
import com.example.washim_cityy.SchoolsActivity;
import com.example.washim_cityy.TemplesActivity;
import com.example.washim_cityy.TemplessActivity;
import com.example.washim_cityy.BusActivity;
import java.util.ArrayList;
public class HomeFragment extends Fragment
{
    TextView tvHospital,tvPolice,tvFire,tvTemples,tvSation,tvPetrol,tvSchool,tvBank,
            tvHospitalHis,tvBusHis,tvPolicelHis,tvTemplesHis,tvFireHis,tvSchoolHis,tvBankHis,tvPumpHis;

    ImageSlider imageSlider;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        View view= inflater.inflate(R.layout.fragment_home, container, false);
        tvHospital=view.findViewById(R.id.tvHospital);
        tvPolice=view.findViewById(R.id.tvPolice);
        tvFire=view.findViewById(R.id.tvFire);
        tvTemples=view.findViewById(R.id.tvTemples);
        tvSation=view.findViewById(R.id.tvSation);
        tvSchool=view.findViewById(R.id.tvSchool);
        tvBank=view.findViewById(R.id.tvBank);
        tvPetrol=view.findViewById(R.id.tvPetrol);

        tvHospitalHis=view.findViewById(R.id.tvHospitalHis);
        tvBankHis=view.findViewById(R.id.tvBankHis);
        tvPolicelHis=view.findViewById(R.id.tvPolicelHis);
        tvTemplesHis=view.findViewById(R.id.tvTemplesHis);
        tvFireHis=view.findViewById(R.id.tvFireHis);
        tvSchoolHis=view.findViewById(R.id.tvSchoolHis);
        tvBusHis=view.findViewById(R.id.tvBusHis);
        tvPumpHis=view.findViewById(R.id.tvPumpHis);
        imageSlider=view.findViewById(R.id.isEducationImg);

        ArrayList<SlideModel> slideModelArrayList = new ArrayList<>();
        slideModelArrayList.add(new SlideModel(R.drawable.app_logo, ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.h1,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.b3,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.bn1,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.f1,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.pp1,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.s1,ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.t1,ScaleTypes.CENTER_CROP));

        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.ZOOM_OUT);

        imageSlider.setItemClickListener(new ItemClickListener() {
            @Override
            public void onItemSelected(int i) {
                Intent intent=new Intent(getActivity(), Contact_Us_Activity.class);
                startActivity(intent);
            }

            @Override
            public void doubleClick(int i) {

            }
        });



        tvHospital.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), HosActivity.class);
                startActivity(i);
            }
        });
        tvPolice.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), Polies1Activity.class);
                startActivity(i);
            }
        });
        tvFire.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), Fire1Activity.class);
                startActivity(i);
            }
        });
        tvSchool.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), SchoolsActivity.class);
                startActivity(i);
            }
        });
        tvSation.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), Bus1Activity.class);
                startActivity(i);
            }
        });
        tvBank.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), Bank1Activity.class);
                startActivity(i);
            }
        });
        tvTemples.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), TemplessActivity.class);
                startActivity(i);
            }
        });
        tvPetrol.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), Pump1Activity.class);
                startActivity(i);
            }
        });


        tvHospitalHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
               Intent i =new Intent(getActivity(), ReynoldMemorialHospitalActivity.class);
               startActivity(i);
            }
        });
        tvBusHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), BusActivity.class);
                startActivity(i);
            }
        });
        tvPolicelHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), PoliesActivity.class);
                startActivity(i);
            }
        });
        tvTemplesHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), TemplesActivity.class);
                startActivity(i);
            }
        });
        tvFireHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), FireActivity.class);
                startActivity(i);
            }
        });
        tvSchoolHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i =new Intent(getActivity(), SchoolActivity.class);
                startActivity(i);
            }
        });
        tvBankHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i= new Intent(getActivity(), BankActivity.class);
                startActivity(i);
            }
        });
        tvPumpHis.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent i= new Intent(getActivity(), PumpActivity.class);
                startActivity(i);
            }
        });
        Toast.makeText(getActivity(), "Home Fragment Open", Toast.LENGTH_SHORT).show();
        return view;
    }
}