package com.example.myapplication;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor sensorTemperatura, sensorUmidade, sensorLuz;

    private EditText edTemp;

    private EditText edLuz;

    private EditText edUmidade;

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

        edTemp = (EditText) findViewById(R.id.edTemp);
        edUmidade = (EditText) findViewById(R.id.edUmidade);
        edLuz = (EditText) findViewById(R.id.edLuz);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        sensorTemperatura = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
        sensorUmidade = sensorManager.getDefaultSensor(Sensor.TYPE_RELATIVE_HUMIDITY);
        sensorLuz = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);

        if (sensorTemperatura != null) {
            sensorManager.registerListener(this, sensorTemperatura, sensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Sensor de temperatura indisponível!", Toast.LENGTH_LONG).show();
        }

        if (sensorUmidade != null) {
            sensorManager.registerListener(this, sensorUmidade, sensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Sensor de umidade indisponível!", Toast.LENGTH_LONG).show();
        }

        if (sensorLuz != null) {
            sensorManager.registerListener(this, sensorLuz, sensorManager.SENSOR_DELAY_NORMAL);
        } else {
            Toast.makeText(this, "Sensor de luz indisponível!", Toast.LENGTH_LONG).show();
        }

    }


    @Override
    public void onSensorChanged(SensorEvent event) {

        switch (event.sensor.getType()) {

            case Sensor.TYPE_AMBIENT_TEMPERATURE:
                edTemp.setText(event.values[0] + " °C");
                break;

            case Sensor.TYPE_RELATIVE_HUMIDITY:
                edUmidade.setText(event.values[0] + " %");
                break;

            case Sensor.TYPE_LIGHT:
                edLuz.setText(event.values[0] + " lux");
                break;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}