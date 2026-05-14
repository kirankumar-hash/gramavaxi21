package com.rural.gramavaxi

import com.rural.gramavaxi.data.AnimalSpecies
import com.rural.gramavaxi.data.VaccinationStatus
import com.rural.gramavaxi.data.VaccineScheduler
import com.rural.gramavaxi.data.VaccineType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class VaccineSchedulerTest {
    @Test
    fun fmdNextDueDateAddsSixMonths() {
        val next = VaccineScheduler.calculateNextDueDate(LocalDate.of(2026, 1, 1), VaccineType.FMD)
        assertEquals(LocalDate.of(2026, 7, 1), next)
    }

    @Test
    fun cattleRecommendationsIncludeCoreVaccines() {
        val vaccines = VaccineScheduler.recommendedVaccines(AnimalSpecies.CATTLE)
        assertTrue(vaccines.contains(VaccineType.FMD))
        assertTrue(vaccines.contains(VaccineType.HS))
        assertTrue(vaccines.contains(VaccineType.BQ))
    }

    @Test
    fun overdueStatusWhenDateIsPast() {
        val status = VaccineScheduler.status(
            nextDueDate = LocalDate.of(2026, 5, 1),
            today = LocalDate.of(2026, 5, 12)
        )
        assertEquals(VaccinationStatus.OVERDUE, status)
    }

    @Test
    fun dueSoonStatusWithinSevenDays() {
        val status = VaccineScheduler.status(
            nextDueDate = LocalDate.of(2026, 5, 18),
            today = LocalDate.of(2026, 5, 12)
        )
        assertEquals(VaccinationStatus.DUE_SOON, status)
    }
}
