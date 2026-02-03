package com.maps.mod_amongus;

import android.app.DatePickerDialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView textYearA, textYearB, textYearGapResult;
    private AppCompatButton btnPickYearA, btnPickYearB, btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private int yearA = -1, yearB = -1;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textYearA = findViewById(R.id.textYearA);
        textYearB = findViewById(R.id.textYearB);
        btnPickYearA = findViewById(R.id.btnPickYearA);
        btnPickYearB = findViewById(R.id.btnPickYearB);
        btnCalculate = findViewById(R.id.btnCalculateYearGap);
        btnCopy = findViewById(R.id.btnCopyYearGap);
        btnShare = findViewById(R.id.btnShareYearGap);
        btnReset = findViewById(R.id.btnResetYearGap);
        resultCard = findViewById(R.id.resultCardYearGap);
        textYearGapResult = findViewById(R.id.textYearGapResult);

        textYearA.setText("Pick Year A");
        textYearB.setText("Pick Year B");
        resultCard.setVisibility(View.VISIBLE);
        textYearGapResult.setText("Year difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnPickYearA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showYearPicker(true);
            }
        });

        btnPickYearB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showYearPicker(false);
            }
        });

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateYearGap();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void showYearPicker(final boolean isA) {
        // Android standard DatePickerDialog for year only
        final Calendar cal = Calendar.getInstance();
        int initialYear = cal.get(Calendar.YEAR);
        DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            if (isA) {
                yearA = year;
                textYearA.setText("Year A: " + year);
            } else {
                yearB = year;
                textYearB.setText("Year B: " + year);
            }
        }, initialYear, 0, 1);

        View dayView = dialog.getDatePicker().findViewById(getResources().getIdentifier("day", "id", "android"));
        if (dayView != null) {
            dayView.setVisibility(View.GONE);
        }
        View monthView = dialog.getDatePicker().findViewById(getResources().getIdentifier("month", "id", "android"));
        if (monthView != null) {
            monthView.setVisibility(View.GONE);
        }

        dialog.show();
    }

    private void calculateYearGap() {
        if (yearA == -1 || yearB == -1) {
            Toast.makeText(this, "Please select both years.", Toast.LENGTH_SHORT).show();
            return;
        }
        int diff = Math.abs(yearA - yearB);
        resultText = String.format("Year difference: %d", diff);
        textYearGapResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("YearGap Result", resultText);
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
        yearA = -1;
        yearB = -1;
        textYearA.setText("Pick Year A");
        textYearB.setText("Pick Year B");
        resultText = "";
        textYearGapResult.setText("Year difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}