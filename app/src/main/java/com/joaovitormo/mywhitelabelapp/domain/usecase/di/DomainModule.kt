package com.joaovitormo.mywhitelabelapp.domain.usecase.di

import com.joaovitormo.mywhitelabelapp.domain.usecase.CreateProductUseCase
import com.joaovitormo.mywhitelabelapp.domain.usecase.CreateProductUseCaseImpl
import com.joaovitormo.mywhitelabelapp.domain.usecase.GetProductUseCaseImpl
import com.joaovitormo.mywhitelabelapp.domain.usecase.GetProductsUseCase
import com.joaovitormo.mywhitelabelapp.domain.usecase.UploadProductImageUseCase
import com.joaovitormo.mywhitelabelapp.domain.usecase.UploadProductImageUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface DomainModule {

    @Binds
    fun bindCrateProductUseCase(useCase: CreateProductUseCaseImpl): CreateProductUseCase

    @Binds
    fun bindGetProductsUseCase(useCase: GetProductUseCaseImpl): GetProductsUseCase

    @Binds
    fun bindUploadImageUseCase(useCase: UploadProductImageUseCaseImpl): UploadProductImageUseCase
}