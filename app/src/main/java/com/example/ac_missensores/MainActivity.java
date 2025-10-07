package com.example.ac_missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btnActualizar;
    private RecyclerView recyclerView;

    private SensorManager gestorSensor;
    private List<SensorItem> listaSensores;
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        btnActualizar = findViewById(R.id.button);
        recyclerView = findViewById(R.id.recyclerView);


        gestorSensor = (SensorManager) getSystemService(SENSOR_SERVICE);
        listaSensores = new ArrayList<>();


        adapter = new SensorAdapter(listaSensores);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);


        cargarSensores();


        btnActualizar.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(this, "Lista actualizada", Toast.LENGTH_SHORT).show();
        });
    }

    private void cargarSensores() {

        List<Sensor> sensores = gestorSensor.getSensorList(Sensor.TYPE_ALL);
        listaSensores.clear();


        for (Sensor s : sensores) {
            SensorItem item = new SensorItem(
                    s.getName(),
                    s.getVendor(),
                    s.getStringType(),
                    s.getVersion()
            );
            listaSensores.add(item);
        }

        adapter.notifyDataSetChanged();
    }
}
