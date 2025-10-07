package com.joaovitormo.mywhitelabelapp.domain.usecase

import com.joaovitormo.mywhitelabelapp.domain.model.Product

interface GetProductsUseCase {

    suspend operator fun invoke(): List<Product>
}