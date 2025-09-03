package com.example.aeropuerto2.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.annotation.NonNull;

@Entity(tableName = "registros_huellas")
public class RegistroHuella {
    @PrimaryKey(autoGenerate = true)
    private long id;

    @NonNull
    @ColumnInfo(name = "nombre")
    private String nombre;

    @NonNull
    @ColumnInfo(name = "apellido")
    private String apellido;

    @NonNull
    @ColumnInfo(name = "nacionalidad")
    private String nacionalidad;

    @NonNull
    @ColumnInfo(name = "numero_pasaporte")
    private String numeroPasaporte;

    @ColumnInfo(name = "fecha_registro")
    private long fechaRegistro;

    @ColumnInfo(name = "datos_huella", typeAffinity = ColumnInfo.BLOB)
    private byte[] datosHuella;

    // Constructor por defecto requerido por Room
    public RegistroHuella() {}

    public RegistroHuella(@NonNull String nombre, @NonNull String apellido,
                         @NonNull String nacionalidad, @NonNull String numeroPasaporte,
                         long fechaRegistro, byte[] datosHuella) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacionalidad = nacionalidad;
        this.numeroPasaporte = numeroPasaporte;
        this.fechaRegistro = fechaRegistro;
        this.datosHuella = datosHuella;
    }

    // Getters
    public long getId() { return id; }
    @NonNull public String getNombre() { return nombre; }
    @NonNull public String getApellido() { return apellido; }
    @NonNull public String getNacionalidad() { return nacionalidad; }
    @NonNull public String getNumeroPasaporte() { return numeroPasaporte; }
    public long getFechaRegistro() { return fechaRegistro; }
    public byte[] getDatosHuella() { return datosHuella; }

    // Setters
    public void setId(long id) { this.id = id; }
    public void setNombre(@NonNull String nombre) { this.nombre = nombre; }
    public void setApellido(@NonNull String apellido) { this.apellido = apellido; }
    public void setNacionalidad(@NonNull String nacionalidad) { this.nacionalidad = nacionalidad; }
    public void setNumeroPasaporte(@NonNull String numeroPasaporte) { this.numeroPasaporte = numeroPasaporte; }
    public void setFechaRegistro(long fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setDatosHuella(byte[] datosHuella) { this.datosHuella = datosHuella; }
}
