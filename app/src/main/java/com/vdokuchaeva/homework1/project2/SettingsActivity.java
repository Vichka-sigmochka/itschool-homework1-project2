package com.vdokuchaeva.homework1.project2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

public class SettingsActivity extends AppCompatActivity {

    private EditText editText;
    private SeekBar sizeSeekBar;
    private TextView sizeText;
    private RadioGroup colorGroup;
    private CheckBox boldCheck, italicCheck;
    private Button showButton;

    private int size = 20;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        editText = findViewById(R.id.editText);
        sizeSeekBar = findViewById(R.id.sizeSeekBar);
        sizeText = findViewById(R.id.sizeText);
        colorGroup = findViewById(R.id.colorGroup);
        boldCheck = findViewById(R.id.boldCheck);
        italicCheck = findViewById(R.id.italicCheck);
        showButton = findViewById(R.id.showButton);

        sizeSeekBar.setMax(36);
        sizeSeekBar.setProgress(8);
        sizeText.setText("Размер: " + size + " sp");

        sizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                size = 12 + progress;
                sizeText.setText("Размер: " + size + " sp");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        showButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = editText.getText().toString();
                int colorId = colorGroup.getCheckedRadioButtonId();
                String color = "black";
                if (colorId == R.id.redRadio) color = "red";
                else if (colorId == R.id.blueRadio) color = "blue";
                else if (colorId == R.id.greenRadio) color = "green";

                boolean isBold = boldCheck.isChecked();
                boolean isItalic = italicCheck.isChecked();

                Intent intent = new Intent(SettingsActivity.this, PreviewActivity.class);

                intent.putExtra("TEXT", text);
                intent.putExtra("SIZE", size);
                intent.putExtra("COLOR", color);
                intent.putExtra("BOLD", isBold);
                intent.putExtra("ITALIC", isItalic);

                startActivity(intent);
            }
        });
    }
}