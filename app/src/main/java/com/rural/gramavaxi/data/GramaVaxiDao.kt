package com.rural.gramavaxi.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface GramaVaxiDao {
    @Query("SELECT * FROM farmer_profile WHERE id = 1")
    fun observeProfile(): Flow<FarmerProfile?>

    @Upsert
    suspend fun saveProfile(profile: FarmerProfile)

    @Query("SELECT * FROM animals ORDER BY registeredAt DESC, name ASC")
    fun observeAnimals(): Flow<List<Animal>>

    @Query("SELECT * FROM animals WHERE id = :id")
    fun observeAnimal(id: Long): Flow<Animal?>

    @Insert
    suspend fun insertAnimal(animal: Animal): Long

    @Delete
    suspend fun deleteAnimal(animal: Animal)

    @Query("SELECT * FROM vaccination_records ORDER BY nextDueOn ASC")
    fun observeVaccinations(): Flow<List<VaccinationRecord>>

    @Query("SELECT * FROM vaccination_records WHERE animalId = :animalId ORDER BY administeredOn DESC")
    fun observeVaccinationsForAnimal(animalId: Long): Flow<List<VaccinationRecord>>

    @Insert
    suspend fun insertVaccination(record: VaccinationRecord): Long

    @Query("SELECT * FROM camp_events ORDER BY date ASC")
    fun observeCampEvents(): Flow<List<CampEvent>>

    @Insert
    suspend fun insertCampEvent(event: CampEvent): Long

    @Query("SELECT * FROM sick_reports ORDER BY createdOn DESC")
    fun observeSickReports(): Flow<List<SickReport>>

    @Insert
    suspend fun insertSickReport(report: SickReport): Long

}
