package com.rural.gramavaxi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rural.gramavaxi.data.Animal
import com.rural.gramavaxi.data.AnimalCard
import com.rural.gramavaxi.data.AnimalSpecies
import com.rural.gramavaxi.data.CampEvent
import com.rural.gramavaxi.data.FarmerProfile
import com.rural.gramavaxi.data.GramaVaxiRepository
import com.rural.gramavaxi.data.Severity
import com.rural.gramavaxi.data.SickReport
import com.rural.gramavaxi.data.VaccinationRecord
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

data class GramaVaxiUiState(
    val profile: FarmerProfile? = null,
    val animalCards: List<AnimalCard> = emptyList(),
    val vaccinations: List<VaccinationRecord> = emptyList(),
    val camps: List<CampEvent> = emptyList(),
    val reports: List<SickReport> = emptyList()
)

class GramaVaxiViewModel(private val repository: GramaVaxiRepository) : ViewModel() {
    val uiState: StateFlow<GramaVaxiUiState> = combine(
        repository.profile,
        repository.animalCards,
        repository.vaccinations,
        repository.campEvents,
        repository.sickReports
    ) { profile, cards, vaccinations, camps, reports ->
        GramaVaxiUiState(profile, cards, vaccinations, camps, reports)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GramaVaxiUiState())

    fun saveProfile(name: String, village: String, taluk: String) = viewModelScope.launch {
        repository.saveProfile(name, village, taluk)
    }

    fun addAnimal(name: String, species: AnimalSpecies, breed: String, dateOfBirth: LocalDate) = viewModelScope.launch {
        repository.addAnimal(name, species, breed, dateOfBirth)
    }

    fun markVaccinated(record: VaccinationRecord) = viewModelScope.launch {
        repository.markVaccinated(record)
    }

    fun addCamp(location: String, date: LocalDate, timeLabel: String, notes: String) = viewModelScope.launch {
        repository.addCamp(location, date, timeLabel, notes)
    }

    fun addSickReport(animal: Animal, symptoms: List<String>, severity: Severity, durationDays: Int) = viewModelScope.launch {
        repository.addSickReport(animal.id, symptoms, severity, durationDays)
    }
}

class GramaVaxiViewModelFactory(private val repository: GramaVaxiRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return GramaVaxiViewModel(repository) as T
    }
}
