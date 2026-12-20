package com.example.taskmanagement.fcmdebug;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FcmDAO {
    @Insert
    void insertData (FcmEntity fmcEntity);
    @Query("SELECT * FROM fmc_entity")
    List<FcmEntity> getList();
}
