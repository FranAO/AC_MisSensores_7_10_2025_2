package com.example.ac_missensores_7_10_2025;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView listaSensores;
    Button btnActualizar;
    SensorManager gestorSensores;
    SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listaSensores = findViewById(R.id.listaSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        listaSensores.setLayoutManager(new GridLayoutManager(this, 2));

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        adapter = new SensorAdapter(gestorSensores.getSensorList(Sensor.TYPE_ALL));
        listaSensores.setAdapter(adapter);

        btnActualizar.setOnClickListener(v -> {
            adapter.reemplazarTodo(gestorSensores.getSensorList(Sensor.TYPE_ALL));
            Toast.makeText(this, "Lista actualizada", Toast.LENGTH_SHORT).show();
        });
    }
    static class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.VH> {
        final List<Sensor> data = new ArrayList<>();

        SensorAdapter(List<Sensor> inicial) {
            if (inicial != null) data.addAll(inicial);
        }

        void reemplazarTodo(List<Sensor> nueva) {
            data.clear();
            if (nueva != null) data.addAll(nueva);
            notifyDataSetChanged();
        }

        @Override
        public VH onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_sensor, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(VH h, int position) {
            Sensor s = data.get(position);
            h.nombre.setText(s.getName());
            h.tipo.setText("Tipo: " + s.getStringType());
            h.version.setText("Versión: " + s.getVersion());
            h.potencia.setText("Potencia: " + s.getPower());
        }

        @Override
        public int getItemCount() { return data.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView nombre, tipo, version, potencia;
            VH(View v) {
                super(v);
                nombre   = v.findViewById(R.id.tvNombre);
                tipo     = v.findViewById(R.id.tvTipo);
                version  = v.findViewById(R.id.tvVersion);
                potencia = v.findViewById(R.id.tvPotencia);
            }
        }
    }
}
