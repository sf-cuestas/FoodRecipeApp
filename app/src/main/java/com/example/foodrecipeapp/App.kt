package com.example.foodrecipeapp

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.example.foodrecipeapp.api.AuthenticationNetworkModule
import com.example.foodrecipeapp.api.NetworkModule
import com.example.foodrecipeapp.authentication.injection.AuthenticationModule
import com.example.foodrecipeapp.home.injection.HomeModule
import com.example.foodrecipeapp.home.injection.RecipeModule
import com.example.foodrecipeapp.search.injection.SearchModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.component.KoinComponent
import org.koin.core.context.startKoin

val Context.dataStore by preferencesDataStore(name = "appData")
class App : Application(), KoinComponent {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                AuthenticationNetworkModule,
                NetworkModule,
                AuthenticationModule,
                HomeModule,
                RecipeModule,
                SearchModule,
            )
        }
    }
}