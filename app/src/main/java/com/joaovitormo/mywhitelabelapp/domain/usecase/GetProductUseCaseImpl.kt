package com.joaovitormo.mywhitelabelapp.domain.usecase

import com.joaovitormo.mywhitelabelapp.data.ProductRepository
import com.joaovitormo.mywhitelabelapp.domain.model.Product
import javax.inject.Inject

class GetProductUseCaseImpl @Inject constructor(
    private val productRepository: ProductRepository
) : GetProductsUseCase {

    override suspend fun invoke(): List<Product> {
        return productRepository.getProducts()
    }
}