package com.example.washim_cityy;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Contact_Us_Activity extends AppCompatActivity
{
    EditText etMobileNo,etMessage,etRecipient,etSubject,etBody;
    AppCompatButton btnSms,btnEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);
        etMobileNo = findViewById(R.id.etMobileNo);
        etMessage = findViewById(R.id.etMessage);
        etRecipient = findViewById(R.id.etRecipient);
        etSubject = findViewById(R.id.etSubject);
        etBody = findViewById(R.id.etBody);

        btnSms = findViewById(R.id.btnSms);
        btnEmail = findViewById(R.id.btnEmail);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(Contact_Us_Activity.this, new String[]{Manifest.permission.SEND_SMS}, 999);
        }
       btnSms.setOnClickListener(new View.OnClickListener()
       {
           @Override
           public void onClick(View v)
           {
               try
               {

                   String strmobileNo = etMobileNo.getText().toString();
                   String strmessage = etMessage.getText().toString();

                   SmsManager smsManager = SmsManager.getDefault();
                   smsManager.sendTextMessage(strmobileNo, null, strmessage, null, null);
                   Toast.makeText(Contact_Us_Activity.this, "SMS Sent Successfully", Toast.LENGTH_SHORT).show();

                   etMobileNo.setText("");
                   etMessage.setText("");
               }
               catch (Exception e)
               {
                   e.printStackTrace();
                   Toast.makeText(Contact_Us_Activity.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();
               }

           }
       });


        btnEmail.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String strRecipient = etRecipient.getText().toString();
                String strSubject = etSubject.getText().toString();
                String strBody = etBody.getText().toString();

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822");

                intent.putExtra(Intent.EXTRA_EMAIL,new String[]{strRecipient});
                intent.putExtra(Intent.EXTRA_SUBJECT,strSubject);
                intent.putExtra(Intent.EXTRA_TEXT,strBody);

                try
                {
                    startActivity(Intent.createChooser(intent, "Choose an Email App"));

                    etRecipient.setText("");
                    etSubject.setText("");
                    etBody.setText("");
                }
                catch (ActivityNotFoundException e)
                {
                    Toast.makeText(Contact_Us_Activity.this, "No Email Client Found", Toast.LENGTH_SHORT).show();
                }

            }
        });

    }





}