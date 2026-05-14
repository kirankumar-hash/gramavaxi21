package com.rural.gramavaxi

import android.app.Application
import com.rural.gramavaxi.data.GramaVaxiDatabase
import com.rural.gramavaxi.data.GramaVaxiRepository

class GramaVaxiApplication : Application() {
    val database by lazy { GramaVaxiDatabase.create(this) }
    val repository by lazy { GramaVaxiRepository(database.gramaVaxiDao()) }
}
