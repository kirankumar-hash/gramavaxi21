package com.rural.gramavaxi.data

import java.time.LocalDate
import java.time.temporal.ChronoUnit

object VaccineScheduler {
    fun recommendedVaccines(species: AnimalSpecies): List<VaccineType> = when (species) {
        AnimalSpecies.CATTLE -> listOf(VaccineType.FMD, VaccineType.HS, VaccineType.BQ)
        AnimalSpecies.GOAT -> listOf(VaccineType.FMD, VaccineType.PPR, VaccineType.ET)
        AnimalSpecies.SHEEP -> listOf(VaccineType.FMD, VaccineType.ET, VaccineType.SHEEP_POX)
    }

    fun calculateNextDueDate(lastDate: LocalDate, vaccineType: VaccineType): LocalDate = when (vaccineType) {
        VaccineType.FMD -> lastDate.plusMonths(6)
        VaccineType.HS, VaccineType.BQ, VaccineType.PPR, VaccineType.ET, VaccineType.SHEEP_POX -> lastDate.plusYears(1)
    }

    fun firstDueDate(species: AnimalSpecies, dateOfBirth: LocalDate): LocalDate = when (species) {
        AnimalSpecies.CATTLE -> dateOfBirth.plusMonths(4)
        AnimalSpecies.GOAT, AnimalSpecies.SHEEP -> dateOfBirth.plusMonths(3)
    }

    fun status(nextDueDate: LocalDate, today: LocalDate = LocalDate.now()): VaccinationStatus {
        val days = ChronoUnit.DAYS.between(today, nextDueDate)
        return when {
            days < 0 -> VaccinationStatus.OVERDUE
            days <= 7 -> VaccinationStatus.DUE_SOON
            else -> VaccinationStatus.UP_TO_DATE
        }
    }
}
