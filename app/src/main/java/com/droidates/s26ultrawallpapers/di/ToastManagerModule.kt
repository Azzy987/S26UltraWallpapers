package com.droidates.s26ultrawallpapers.di

import com.droidates.s26ultrawallpapers.ui.components.ToastManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ToastManagerModule {
    
    @Provides
    @Singleton
    fun provideToastManager(): ToastManager {
        return ToastManager()
    }
} 