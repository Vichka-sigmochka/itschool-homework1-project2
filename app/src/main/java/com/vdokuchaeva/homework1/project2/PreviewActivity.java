package com.vdokuchaeva.homework1.project2;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

public class PreviewActivity extends AppCompatActivity {

    private TextView previewText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        previewText = findViewById(R.id.previewText);

        String text = getIntent().getStringExtra("TEXT");
        int size = getIntent().getIntExtra("SIZE", 20);
        String color = getIntent().getStringExtra("COLOR");
        boolean isBold = getIntent().getBooleanExtra("BOLD", false);
        boolean isItalic = getIntent().getBooleanExtra("ITALIC", false);

        previewText.setText(text);

        previewText.setTextSize(size);

        switch (color) {
            case "red":
                previewText.setTextColor(Color.RED);
                break;
            case "blue":
                previewText.setTextColor(Color.BLUE);
                break;
            case "green":
                previewText.setTextColor(Color.GREEN);
                break;
            default:
                previewText.setTextColor(Color.BLACK);
        }
        int style = Typeface.NORMAL;
        if (isBold && isItalic) {
            style = Typeface.BOLD_ITALIC;
        } else if (isBold) {
            style = Typeface.BOLD;
        } else if (isItalic) {
            style = Typeface.ITALIC;
        }

        previewText.setTypeface(Typeface.DEFAULT, style);
    }
}