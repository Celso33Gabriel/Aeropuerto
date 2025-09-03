package com.example.aeropuerto2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import com.google.android.material.textfield.TextInputEditText;
import com.example.aeropuerto2.database.AppDatabase;
import com.example.aeropuerto2.model.RegistroHuella;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroHuellaActivity extends AppCompatActivity {
    private TextInputEditText nombreInput, apellidoInput, nacionalidadInput, pasaporteInput;
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.PromptInfo promptInfo;
    private AppDatabase db;
    private final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_huella);

        // Configurar Toolbar
        @SuppressLint("MissingInflatedId") Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Registro de Huella");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Inicializar vistas
        nombreInput = findViewById(R.id.nombreInput);
        apellidoInput = findViewById(R.id.apellidoInput);
        nacionalidadInput = findViewById(R.id.nacionalidadInput);
        pasaporteInput = findViewById(R.id.pasaporteInput);

        // Inicializar base de datos
        db = AppDatabase.getInstance(this);

        // Configurar biometría
        setupBiometrics();

        findViewById(R.id.registrarButton).setOnClickListener(v -> validarYRegistrar());
    }

    private void setupBiometrics() {
        Executor executor = ContextCompat.getMainExecutor(this);
        biometricPrompt = new BiometricPrompt(this, executor,
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        super.onAuthenticationSucceeded(result);
                        guardarRegistro(result.getCryptoObject());
                    }

                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        super.onAuthenticationError(errorCode, errString);
                        Toast.makeText(RegistroHuellaActivity.this,
                                "Error de autenticación: " + errString, Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onAuthenticationFailed() {
                        super.onAuthenticationFailed();
                        Toast.makeText(RegistroHuellaActivity.this, "Autenticación fallida",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Registro de Huella Dactilar")
                .setSubtitle("Coloque su dedo en el sensor")
                .setNegativeButtonText("Cancelar")
                .build();
    }

    private void validarYRegistrar() {
        String nombre = nombreInput.getText().toString().trim();
        String apellido = apellidoInput.getText().toString().trim();
        String nacionalidad = nacionalidadInput.getText().toString().trim();
        String pasaporte = pasaporteInput.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || nacionalidad.isEmpty() || pasaporte.isEmpty()) {
            Toast.makeText(this, "Todos los campos son requeridos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar nacionalidad
        if (nacionalidad.equalsIgnoreCase("estadounidense") ||
            nacionalidad.equalsIgnoreCase("guatemalteco") ||
            nacionalidad.equalsIgnoreCase("estadounidense") ||
            nacionalidad.equalsIgnoreCase("guatemalteca")) {
            Toast.makeText(this, "No se permite el registro de personas de esta nacionalidad",
                         Toast.LENGTH_LONG).show();
            return;
        }

        // Iniciar autenticación biométrica
        biometricPrompt.authenticate(promptInfo);
    }

    private void guardarRegistro(BiometricPrompt.CryptoObject cryptoObject) {
        String nombre = nombreInput.getText().toString();
        String apellido = apellidoInput.getText().toString();
        String nacionalidad = nacionalidadInput.getText().toString();
        String pasaporte = pasaporteInput.getText().toString();

        RegistroHuella registro = new RegistroHuella(
            nombre,
            apellido,
            nacionalidad,
            pasaporte,
            System.currentTimeMillis(),
            new byte[0] // Placeholder para datos biométricos
        );

        databaseExecutor.execute(() -> {
            db.registroHuellaDao().insert(registro);
            runOnUiThread(() -> {
                Toast.makeText(RegistroHuellaActivity.this,
                    "Registro guardado exitosamente", Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        databaseExecutor.shutdown();
    }
}
