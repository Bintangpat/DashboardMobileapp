package com.example.gridview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    String[] menuNames = {"Profil", "Galeri", "Pengaturan", "Tentang"};
    int[] menuIcons = {
            R.drawable.ic_person,
            R.drawable.ic_gallery,
            R.drawable.ic_settings,
            R.drawable.ic_info
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);

        MenuAdapter adapter = new MenuAdapter(this, menuNames, menuIcons);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {
                switch (position) {
                    case 0:
                        startActivity(new Intent(MainActivity.this, ProfilActivity.class));
                        break;
                    case 1:
                        startActivity(new Intent(MainActivity.this, GaleriActivity.class));
                        break;
                    case 2:
                        startActivity(new Intent(MainActivity.this, PengaturanActivity.class));
                        break;
                    case 3:
                        startActivity(new Intent(MainActivity.this, TentangActivity.class));
                        break;
                }
            }
        });
    }
}
