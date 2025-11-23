package com.joaovitormo.mywhitelabelapp.domain.usecase

import android.net.Uri
import com.joaovitormo.mywhitelabelapp.data.ProductRepository
import com.joaovitormo.mywhitelabelapp.domain.model.Product
import java.util.UUID
import javax.inject.Inject

class CreateProductUseCaseImpl @Inject constructor(
    private val uploadProductImageUseCase: UploadProductImageUseCase,
    private val productRepository: ProductRepository
) : CreateProductUseCase {

    override suspend fun invoke(description: String, price: Double, imageUri: Uri): Product {
        return try {
            //usando mock porque o firebase acabou com o plano free do storage
            //val imageUrl = uploadProductImageUseCase(imageUri)
            val imageMock = "https://png.pngtree.com/png-vector/20221125/ourmid/pngtree-no-image-available-icon-flatvector-illustration-blank-avatar-modern-vector-png-image_40962406.jpg"
            val product = Product(UUID.randomUUID().toString(), description, price, imageMock)
            productRepository.createProduct(product)
        } catch (e: Exception) {
            throw e
        }
    }
}