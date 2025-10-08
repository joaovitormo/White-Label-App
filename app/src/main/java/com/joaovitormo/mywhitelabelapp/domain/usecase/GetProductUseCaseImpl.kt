package com.joaovitormo.mywhitelabelapp.domain.usecase

import com.joaovitormo.mywhitelabelapp.data.ProductRepository
import com.joaovitormo.mywhitelabelapp.domain.model.Product

class GetProductUseCaseImpl(
    private val productRepository: ProductRepository
) : GetProductsUseCase {

    override suspend fun invoke(): List<Product> {
        return productRepository.getProducts()
    }
}