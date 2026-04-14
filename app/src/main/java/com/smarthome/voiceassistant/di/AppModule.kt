package com.smarthome.voiceassistant.di

import android.content.Context
import androidx.room.Room
import com.smarthome.voiceassistant.data.local.AppDatabase
import com.smarthome.voiceassistant.data.remote.TPLinkProtocol
import com.smarthome.voiceassistant.data.repository.DeviceRepositoryImpl
import com.smarthome.voiceassistant.domain.repository.DeviceRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context) = Room.databaseBuilder(ctx, AppDatabase::class.java, "db").build()
    
    @Provides @Singleton
    fun provideTPLinkProtocol() = TPLinkProtocol()
    
    @Provides @Singleton
    fun provideDeviceRepository(db: AppDatabase, tp: TPLinkProtocol): DeviceRepository = DeviceRepositoryImpl(db, tp)
}
