package com.example.mda_1_lab; // palik savo esamą paketo pavadinimą

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Surandame visus 8 mygtukus iš activity_main.xml
        Button button1 = findViewById(R.id.main_activity_button_1);
        Button button2 = findViewById(R.id.main_activity_button_2);
        Button button3 = findViewById(R.id.main_activity_button_3);
        Button button4 = findViewById(R.id.main_activity_button_4);
        Button button5 = findViewById(R.id.main_activity_button_5);
        Button button6 = findViewById(R.id.main_activity_button_6);
        Button button7 = findViewById(R.id.main_activity_button_7);
        Button button8 = findViewById(R.id.main_activity_button_8);

        // 2. Sukuriame Intentus perėjimui į kitus langus
        Intent intent1 = new Intent(this, MainActivity1.class);
        Intent intent2 = new Intent(this, MainActivity2.class);

        // 3. Priskiriame paspaudimo veiksmus (setOnClickListener)
        button1.setOnClickListener(v -> startActivity(intent1));
        button2.setOnClickListener(v -> startActivity(intent2));
    }
}