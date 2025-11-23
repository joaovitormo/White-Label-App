package com.joaovitormo.mywhitelabelapp.data.di

import com.joaovitormo.mywhitelabelapp.data.FirebaseProductDataSource
import com.joaovitormo.mywhitelabelapp.data.ProductDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataSourceModule {

    @Singleton
    @Binds
    fun bindProductDataSource(dataSource: FirebaseProductDataSource): ProductDataSource
}