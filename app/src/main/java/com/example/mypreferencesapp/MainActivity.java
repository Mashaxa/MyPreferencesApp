package com.example.mypreferencesapp;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    TextView tvLoadedText;
    Button btnSave, btnLoad;
    SharedPreferences sPref;
    final String SAVED_TEXT = "saved_text"; //

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // находим элементы по ID
        etName = findViewById(R.id.etName);
        tvLoadedText = findViewById(R.id.tvLoadedText);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        loadText();
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveText();
            }
        });
        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadText();
            }
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        saveText(); // чтобы текст сохранялся автоматически
    }

    // Метод сохранения
    void saveText() {
        sPref = getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor ed = sPref.edit();
        ed.putString(SAVED_TEXT, etName.getText().toString());
        ed.apply();

        Toast.makeText(this, "Текст сохранён!", Toast.LENGTH_SHORT).show();
    }

    // Метод загрузки
    void loadText() {
        sPref = getPreferences(MODE_PRIVATE);
        String loadedText = sPref.getString(SAVED_TEXT, "");
        tvLoadedText.setText(loadedText);

        Toast.makeText(this, "Текст загружен!", Toast.LENGTH_SHORT).show();
    }
}