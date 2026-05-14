package com.rural.gramavaxi.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        FarmerProfile::class,
        Animal::class,
        VaccinationRecord::class,
        CampEvent::class,
        SickReport::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class GramaVaxiDatabase : RoomDatabase() {
    abstract fun gramaVaxiDao(): GramaVaxiDao

    companion object {
        fun create(context: Context): GramaVaxiDatabase = Room.databaseBuilder(
            context,
            GramaVaxiDatabase::class.java,
            "grama_vaxi.db"
        ).build()
    }
}
