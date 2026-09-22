package com.example.lab3;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        FetchData data = new FetchData(this);

        Button searchBtn = findViewById(R.id.search);
        EditText inputTV = findViewById(R.id.input);
        LinearLayout layout = findViewById(R.id.layout);

        searchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = inputTV.getText().toString().trim();

                InputMethodManager imm = (InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(layout.getWindowToken(), 0);

                if(input.isEmpty()) {
                    layout.removeAllViews();
                    Toast.makeText(
                            MainActivity.this,
                            "Enter a name of an artist",
                            Toast.LENGTH_SHORT).show();
                }else{
                    data.asyncTask(input,exists -> {
                        if(!exists){
                            layout.removeAllViews();
                            Toast.makeText(MainActivity.this,
                                    "Artist " + input + " does not exist",
                                    Toast.LENGTH_SHORT).show();
                        }else{
                            layout.removeAllViews();

                            for(String artist : data.getArtistsList()){
                                TextView output = new TextView(MainActivity.this);
                                output.setText(artist);
                                output.setTextSize(26);
                                output.setGravity(Gravity.CENTER);

                                layout.addView(output);
                            }
                        }
                    });
                }
            }
        });
    }
}