package com.rural.gramavaxi.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate

class GramaVaxiRepository(private val dao: GramaVaxiDao) {
    val profile: Flow<FarmerProfile?> = dao.observeProfile()
    val animals: Flow<List<Animal>> = dao.observeAnimals()
    val vaccinations: Flow<List<VaccinationRecord>> = dao.observeVaccinations()
    val campEvents: Flow<List<CampEvent>> = dao.observeCampEvents()
    val sickReports: Flow<List<SickReport>> = dao.observeSickReports()

    val animalCards: Flow<List<AnimalCard>> = combine(animals, vaccinations) { animals, records ->
        animals.map { animal ->
            val next = records
                .filter { it.animalId == animal.id }
                .minByOrNull { it.nextDueOn }
            AnimalCard(
                animal = animal,
                nextRecord = next,
                status = next?.let { VaccineScheduler.status(it.nextDueOn) } ?: VaccinationStatus.DUE_SOON
            )
        }
    }

    fun observeAnimal(id: Long): Flow<Animal?> = dao.observeAnimal(id)
    fun observeVaccinationsForAnimal(id: Long): Flow<List<VaccinationRecord>> = dao.observeVaccinationsForAnimal(id)

    suspend fun saveProfile(name: String, village: String, taluk: String) {
        dao.saveProfile(FarmerProfile(name = name.trim(), village = village.trim(), taluk = taluk.trim()))
    }

    suspend fun addAnimal(name: String, species: AnimalSpecies, breed: String, dateOfBirth: LocalDate): Long {
        val animal = Animal(name = name.trim(), species = species, breed = breed.trim(), dateOfBirth = dateOfBirth)
        val animalId = dao.insertAnimal(animal)
        val firstDue = VaccineScheduler.firstDueDate(animal.species, animal.dateOfBirth)
        VaccineScheduler.recommendedVaccines(animal.species).forEach { vaccine ->
            dao.insertVaccination(
                VaccinationRecord(
                    animalId = animalId,
                    vaccineType = vaccine,
                    administeredOn = animal.registeredAt,
                    nextDueOn = firstDue
                )
            )
        }
        return animalId
    }

    suspend fun markVaccinated(record: VaccinationRecord) {
        val today = LocalDate.now()
        dao.insertVaccination(
            record.copy(
                id = 0,
                administeredOn = today,
                nextDueOn = VaccineScheduler.calculateNextDueDate(today, record.vaccineType)
            )
        )
    }

    suspend fun addCamp(location: String, date: LocalDate, timeLabel: String, notes: String) {
        dao.insertCampEvent(CampEvent(location = location.trim(), date = date, timeLabel = timeLabel, notes = notes.trim()))
    }

    suspend fun addSickReport(animalId: Long, symptoms: List<String>, severity: Severity, durationDays: Int) {
        dao.insertSickReport(
            SickReport(
                animalId = animalId,
                symptoms = symptoms.joinToString(),
                severity = severity,
                durationDays = durationDays
            )
        )
    }
}
