package com.example.aeropuerto2.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import com.example.aeropuerto2.model.RegistroHuella;
import java.util.List;

@Dao
public interface RegistroHuellaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(RegistroHuella registro);

    @Update
    void update(RegistroHuella registro);

    @Delete
    void delete(RegistroHuella registro);

    @Query("SELECT * FROM registros_huellas ORDER BY fecha_registro DESC")
    List<RegistroHuella> getAllRegistros();

    @Query("SELECT * FROM registros_huellas WHERE id = :id")
    RegistroHuella getRegistroById(long id);

    @Query("SELECT * FROM registros_huellas WHERE nacionalidad = :nacionalidad")
    List<RegistroHuella> getRegistrosByNacionalidad(String nacionalidad);

    @Query("SELECT * FROM registros_huellas WHERE fecha_registro >= :startDate AND fecha_registro <= :endDate")
    List<RegistroHuella> getRegistrosByDateRange(long startDate, long endDate);

    @Query("SELECT * FROM registros_huellas WHERE fecha_registro >= :startDate AND fecha_registro <= :endDate AND nacionalidad = :nacionalidad")
    List<RegistroHuella> getRegistrosByDateAndNacionalidad(long startDate, long endDate, String nacionalidad);
}
