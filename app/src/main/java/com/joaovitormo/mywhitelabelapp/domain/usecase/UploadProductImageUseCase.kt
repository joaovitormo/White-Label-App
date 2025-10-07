package com.joaovitormo.mywhitelabelapp.domain.usecase

import android.net.Uri

interface UploadProductImageUseCase {

    //operator = chamar o caso de uso pelo construtor, sem chamar a função invoke
    suspend operator fun invoke(imageUri: Uri): String
}