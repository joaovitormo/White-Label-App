package com.joaovitormo.mywhitelabelapp.domain.usecase

import android.net.Uri
import com.joaovitormo.mywhitelabelapp.data.ProductRepository

class UploadProductImageUseCaseImpl(
    private val productRepository: ProductRepository
) : UploadProductImageUseCase {

    override suspend fun invoke(imageUri: Uri): String {
        return productRepository.uploadProductImage(imageUri)
    }
}