package com.lusia.zlotemysli;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MysliAdapter mysliAdapter;
    private ArrayList<Mysli> listaMysliArrayList = new ArrayList<>();
    private Button dodajMysl;
    private EditText editTextMysl;
    private int[]obrazki = new int[]{
            R.drawable.bow,
            R.drawable.cat,
            R.drawable.bunny,
            R.drawable.flowers,
            R.drawable.lolipops,
            R.drawable.music,
            R.drawable.perfume
    };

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
        recyclerView = findViewById(R.id.recyclerView);
        dodajMysl = findViewById(R.id.dodajMysl);
        editTextMysl = findViewById(R.id.editTextMysl);

        mysliAdapter = new MysliAdapter(MainActivity.this,listaMysliArrayList);
        recyclerView.setAdapter(mysliAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        Random random = new Random();
        dodajMysl.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int index = random.nextInt(obrazki.length);
                        mysliAdapter.dodajMysl(new Mysli(editTextMysl.getText().toString(), obrazki[index]));
                    }
                }
        );
    }
}