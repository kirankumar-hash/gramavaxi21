package com.rural.gramavaxi.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.temporal.ChronoUnit

enum class AnimalSpecies { CATTLE, GOAT, SHEEP }
enum class VaccineType { FMD, HS, BQ, PPR, ET, SHEEP_POX }
enum class VaccinationStatus { UP_TO_DATE, DUE_SOON, OVERDUE }
enum class Severity { MILD, MODERATE, SEVERE }

@Entity(tableName = "farmer_profile")
data class FarmerProfile(
    @PrimaryKey val id: Long = 1,
    val name: String,
    val village: String,
    val taluk: String,
    val language: String = "en",
    val notificationsEnabled: Boolean = true
)

@Entity(tableName = "animals")
data class Animal(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val species: AnimalSpecies,
    val breed: String,
    val dateOfBirth: LocalDate,
    val photoPath: String? = null,
    val registeredAt: LocalDate = LocalDate.now()
) {
    val ageLabel: String
        get() {
            val months = ChronoUnit.MONTHS.between(dateOfBirth, LocalDate.now()).coerceAtLeast(0)
            val years = months / 12
            val rest = months % 12
            return when {
                years > 0 && rest > 0 -> "$years yr $rest mo"
                years > 0 -> "$years yr"
                else -> "$rest mo"
            }
        }
}

@Entity(tableName = "vaccination_records")
data class VaccinationRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val animalId: Long,
    val vaccineType: VaccineType,
    val administeredOn: LocalDate,
    val nextDueOn: LocalDate,
    val administeredBy: String = "Local vet"
)

@Entity(tableName = "camp_events")
data class CampEvent(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val location: String,
    val date: LocalDate,
    val timeLabel: String,
    val notes: String = ""
)

@Entity(tableName = "sick_reports")
data class SickReport(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val animalId: Long,
    val symptoms: String,
    val severity: Severity,
    val durationDays: Int,
    val createdOn: LocalDate = LocalDate.now(),
    val referenceNumber: String = "REF-${System.currentTimeMillis().toString().takeLast(6)}"
)

data class AnimalCard(
    val animal: Animal,
    val nextRecord: VaccinationRecord?,
    val status: VaccinationStatus
)
