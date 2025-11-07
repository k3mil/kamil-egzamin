package com.example.kamil_zadanie;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "KAMIL_APP";

    private int[] images = {
            R.drawable.kot1,
            R.drawable.kot2,
            R.drawable.kot3,
            R.drawable.kot4
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate start");

        final LinearLayout rootLayout = findViewById(R.id.rootLayout);
        final ImageView imageView = findViewById(R.id.imageViewCat);
        final Button btnPrev = findViewById(R.id.btnPrev);
        final Button btnNext = findViewById(R.id.btnNext);
        final EditText etNumber = findViewById(R.id.etNumber);
        final Switch switchBlue = findViewById(R.id.switchBlue);

        Log.d(TAG, "rootLayout=" + rootLayout);
        Log.d(TAG, "imageView=" + imageView);
        Log.d(TAG, "btnPrev=" + btnPrev);
        Log.d(TAG, "btnNext=" + btnNext);
        Log.d(TAG, "etNumber=" + etNumber);
        Log.d(TAG, "switchBlue=" + switchBlue);

        if (imageView != null) {
            imageView.setImageResource(images[currentIndex]);
        }

        if (btnPrev != null && imageView != null) {
            btnPrev.setOnClickListener(v -> {
                currentIndex = (currentIndex - 1 < 0) ? images.length - 1 : currentIndex - 1;
                imageView.setImageResource(images[currentIndex]);
            });
        }

        if (btnNext != null && imageView != null) {
            btnNext.setOnClickListener(v -> {
                currentIndex = (currentIndex + 1) % images.length;
                imageView.setImageResource(images[currentIndex]);
            });
        }

        if (etNumber != null && imageView != null) {
            etNumber.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    try {
                        int number = Integer.parseInt(s.toString());
                        if (number >= 1 && number <= 4) {
                            currentIndex = number - 1;
                            imageView.setImageResource(images[currentIndex]);
                        }
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }

                @Override
                public void afterTextChanged(Editable s) { }
            });
        }

        if (switchBlue != null && rootLayout != null) {
            switchBlue.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int color = isChecked
                        ? ContextCompat.getColor(this, R.color.blue_bg)
                        : ContextCompat.getColor(this, R.color.teal_main);
                rootLayout.setBackgroundColor(color);
            });
        }

        Log.d(TAG, "onCreate end");
    }
}
