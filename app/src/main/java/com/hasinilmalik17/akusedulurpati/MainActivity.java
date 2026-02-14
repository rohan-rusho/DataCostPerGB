package com.hasinilmalik17.akusedulurpati;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPlanPrice, editTextGB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textDataCostPerGBResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPlanPrice = findViewById(R.id.editTextPlanPrice);
        editTextGB = findViewById(R.id.editTextGB);
        btnCalculate = findViewById(R.id.btnCalculateDataCostPerGB);
        btnCopy = findViewById(R.id.btnCopyDataCostPerGB);
        btnShare = findViewById(R.id.btnShareDataCostPerGB);
        btnReset = findViewById(R.id.btnResetDataCostPerGB);
        resultCard = findViewById(R.id.resultCardDataCostPerGB);
        textDataCostPerGBResult = findViewById(R.id.textDataCostPerGBResult);

        resultCard.setVisibility(View.VISIBLE);
        textDataCostPerGBResult.setText("Cost per GB will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDataCostPerGB();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateDataCostPerGB() {
        String priceStr = editTextPlanPrice.getText().toString().trim();
        String gbStr = editTextGB.getText().toString().trim();

        if (priceStr.isEmpty() || gbStr.isEmpty()) {
            Toast.makeText(this, "Enter plan price and GB.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            double gb = Double.parseDouble(gbStr);

            if (price <= 0 || gb <= 0) {
                resultText = "Price and GB must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double perGB = price / gb;
                resultText = "Cost per GB: " + String.format("%.2f", perGB);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textDataCostPerGBResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textDataCostPerGBResult.setText("Cost per GB will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DataCostPerGB Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPlanPrice.setText("");
        editTextGB.setText("");
        resultText = "";
        textDataCostPerGBResult.setText("Cost per GB will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}