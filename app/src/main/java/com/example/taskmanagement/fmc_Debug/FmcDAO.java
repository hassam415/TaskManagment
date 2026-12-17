package com.example.taskmanagement.fmc_Debug;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import retrofit2.http.GET;

@Dao
public interface FmcDAO {
    @Insert
    void insertData (Fmc_Entity fmcEntity);
    @Query("SELECT * FROM fmc_entity")
    List<Fmc_Entity> getList();
}
