package com.example.washim_cityy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

import java.text.BreakIterator;

public class QRCodeScannerActivity extends AppCompatActivity
{

    TextView tvQrTextView;
    AppCompatButton acbtnQrButton;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrcode_scanner);
        tvQrTextView = findViewById(R.id.tvQrTextView);
        acbtnQrButton = findViewById(R.id.acbtnQrButton);

        acbtnQrButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                IntentIntegrator integrator = new IntentIntegrator(QRCodeScannerActivity.this);
                integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE);
                integrator.setPrompt("Scan a QR Code");
                integrator.setCameraId(0);
                integrator.setBeepEnabled(true);
                integrator.setOrientationLocked(true);
                integrator.setTorchEnabled(true);
                integrator.initiateScan();

            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
    {

        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);

        if (result != null && result.getContents() != null)
        {
            tvQrTextView.setText(result.getContents());
            acbtnQrButton.setText("Scan Again");
        }
        else
        {
            super.onActivityResult(requestCode, resultCode, data);
        }


    }
}