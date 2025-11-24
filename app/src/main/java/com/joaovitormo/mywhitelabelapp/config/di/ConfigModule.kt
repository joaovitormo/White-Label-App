package com.joaovitormo.mywhitelabelapp.config.di

import com.joaovitormo.mywhitelabelapp.config.Config
import com.joaovitormo.mywhitelabelapp.config.ConfigImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface ConfigModule {

    @Binds
    fun bindConfig(config: ConfigImpl): Config
}