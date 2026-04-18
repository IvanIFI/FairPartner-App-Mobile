package com.ferrinsa.fairpartner.mobile.core.constants

object ValidationConstants {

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




}