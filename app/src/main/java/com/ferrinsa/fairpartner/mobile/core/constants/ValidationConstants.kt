package com.ferrinsa.fairpartner.mobile.core.constants

object ValidationConstants {

    // AUTH
    const val EMPTY_USER = "Email obligatorio"
    const val INVALID_EMAIL = "Formato de email no válido"
    const val EMPTY_PASSWORD = "Contraseña obligatoria"
    const val INVALID_PASSWORD = """
                                    La contraseña debe tener al menos:
                                    - 8 caracteres
                                    - una mayúscula
                                    - una minúscula
                                    - un número
                                    - un símbolo
                                 """

    // EXPENSE FORM
    const val EMPTY_TITLE = "El título es obligatorio"
    const val EMPTY_AMOUNT = "La cantidad es obligatoria"
    const val INVALID_AMOUNT = "Cantidad inválida"

    // EXPENSE VALIDATION (domain)
    const val INVALID_SUM = "La suma no coincide"
    const val INVALID_PAYER = "El pagador no está en el reparto"

    // PAYER SHEET
    const val PAYER_REQUIRED = "Debes seleccionar un pagador"
    const val AMOUNTS_REQUIRED = "Debes introducir cantidades"





}