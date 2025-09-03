package com.example.aeropuerto2;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.aeropuerto2.database.AppDatabase;
import com.example.aeropuerto2.model.RegistroHuella;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConsultaRegistrosActivity extends AppCompatActivity {
    private TextInputEditText fechaInicioInput;
    private TextInputEditText fechaFinInput;
    private TextInputEditText nacionalidadFiltroInput;
    private RecyclerView registrosRecyclerView;
    private AppDatabase db;
    private RegistrosAdapter adapter;
    private final Calendar calendarInicio = Calendar.getInstance();
    private final Calendar calendarFin = Calendar.getInstance();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", new Locale("es", "ES"));
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta_registros);

        // Configurar Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Consulta de Registros");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Inicializar vistas
        fechaInicioInput = findViewById(R.id.fechaInicioInput);
        fechaFinInput = findViewById(R.id.fechaFinInput);
        nacionalidadFiltroInput = findViewById(R.id.nacionalidadFiltroInput);
        registrosRecyclerView = findViewById(R.id.registrosRecyclerView);

        // Configurar RecyclerView
        registrosRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RegistrosAdapter();
        registrosRecyclerView.setAdapter(adapter);

        // Inicializar base de datos
        db = AppDatabase.getInstance(this);

        // Configurar selectores de fecha
        configurarSelectorFecha(fechaInicioInput, calendarInicio);
        configurarSelectorFecha(fechaFinInput, calendarFin);

        // Configurar botón de búsqueda
        findViewById(R.id.buscarButton).setOnClickListener(v -> buscarRegistros());
    }

    private void configurarSelectorFecha(TextInputEditText editText, Calendar calendar) {
        editText.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    editText.setText(dateFormat.format(calendar.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.show();
        });
    }

    private void buscarRegistros() {
        if (fechaInicioInput.getText().toString().isEmpty() ||
            fechaFinInput.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor seleccione ambas fechas", Toast.LENGTH_SHORT).show();
            return;
        }

        String nacionalidad = nacionalidadFiltroInput.getText().toString().trim();

        calendarInicio.set(Calendar.HOUR_OF_DAY, 0);
        calendarInicio.set(Calendar.MINUTE, 0);
        calendarInicio.set(Calendar.SECOND, 0);

        calendarFin.set(Calendar.HOUR_OF_DAY, 23);
        calendarFin.set(Calendar.MINUTE, 59);
        calendarFin.set(Calendar.SECOND, 59);

        executorService.execute(() -> {
            List<RegistroHuella> registros;
            if (nacionalidad.isEmpty()) {
                registros = db.registroHuellaDao()
                    .getRegistrosByDateRange(calendarInicio.getTimeInMillis(),
                                          calendarFin.getTimeInMillis());
            } else {
                registros = db.registroHuellaDao()
                    .getRegistrosByDateAndNacionalidad(calendarInicio.getTimeInMillis(),
                                                     calendarFin.getTimeInMillis(),
                                                     nacionalidad);
            }

            runOnUiThread(() -> {
                if (registros != null && !registros.isEmpty()) {
                    adapter.setRegistros(registros);
                } else {
                    Toast.makeText(this, "No se encontraron registros", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}
