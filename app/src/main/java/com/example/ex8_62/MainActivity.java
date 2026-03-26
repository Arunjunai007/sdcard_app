package com.example.ex8_62;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button btnSave, btnRead, btnClear;

    String fileName = "myfile.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        btnSave = findViewById(R.id.btnSave);
        btnRead = findViewById(R.id.btnRead);
        btnClear = findViewById(R.id.btnClear);

        // Permission
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                        Manifest.permission.READ_EXTERNAL_STORAGE}, 1);

        // SAVE
        btnSave.setOnClickListener(v -> {
            try {
                File file = new File(getExternalFilesDir(null), fileName);
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(editText.getText().toString().getBytes());
                fos.close();

                Toast.makeText(this, "Saved to SD Card", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // READ
        btnRead.setOnClickListener(v -> {
            try {
                File file = new File(getExternalFilesDir(null), fileName);
                FileInputStream fis = new FileInputStream(file);

                byte[] data = new byte[(int) file.length()];
                fis.read(data);
                fis.close();

                editText.setText(new String(data));

                Toast.makeText(this, "Read from SD Card", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // CLEAR
        btnClear.setOnClickListener(v -> editText.setText(""));
    }
}