package com.example.noteapp.data.deo

import androidx.room.*
import com.example.noteapp.data.model.Label
import kotlinx.coroutines.flow.Flow


@Dao
interface LabelDao {
    @Query("SELECT * FROM labels ORDER BY name ASC")
    fun getAllLabels(): Flow<List<Label>>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(label: Label): Long


    @Delete
    suspend fun delete(label: Label)
}