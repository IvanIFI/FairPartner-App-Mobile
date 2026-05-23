package com.ferrinsa.fairpartner.mobile.core.constants

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiPeople

object UIConstants {

    // GENERAL
    const val APP_TITLE = "FairPartner"
    const val APP_LOGO_DESCRIPTION = "Logo"
    const val CURRENCY_TEXT = "Euros:"
    const val CURRENCY_LABEL_SUFFIX = "(€)"
    const val BACK_BUTTON_DESCRIPTION = "Volver"

    // TOP BARS
    const val TOPBAR_ACCOUNT = "Cuenta"

    const val CREATE_TOPBAR_TITLE = "Añadir gasto"
    const val CREATE_TOPBAR_ACTION_TEXT = "Crear"
    const val ACTION_TEXT_CREATE_TOP_BAR = "Crear"

    const val GENERAL_TOP_BAR_TITLE_DETAIL_GROUP = "Detalle grupo"
    const val GENERAL_TOP_BAR_TITLE_DETAIL_EXPENSE = "Detalle gasto"
    const val GENERAL_TOP_BAR_TITLE_DETAIL_SETTLEMENT = "Detalle liquidación"
    const val GENERAL_TOP_BAR_TITLE_NEW_GROUP = "Nuevo grupo"
    const val GENERAL_TOP_BAR_TITLE_NEW_SETTLEMENT = "Nueva liquidación"

    // BUTTONS
    const val LOGIN_BUTTON_TEXT = "Login"
    const val SIGN_UP_TEXT = "Regístrate"

    const val NEW_GROUP_CREATE_BUTTON = "Crear grupo"
    const val NEW_SETTLEMENT_BUTTON = "Liquidar"
    const val NEW_SETTLEMENT_CREATE_BUTTON = "Crear liquidación"

    const val CONFIG_PAYER_BUTTON = "Seleccionar pagador"
    const val CONFIRM_BUTTON_CONFIG_PAYER = "Confirmar"

    const val UPDATE_GROUP_BUTTON = "Modificar grupo"
    const val EXPORT_BUTTON = "Exportar"

    const val DIALOG_CONFIRM_BUTTON = "Confirmar"
    const val DIALOG_CANCEL_BUTTON = "Cancelar"

    const val CONFIRM_BUTTON_DIALOG = "Ok"
    const val ERROR_CONTENT_BUTTON = "Reintentar"

    // DETAIL SCREEN ACTION BUTTONS
    const val GROUP_DETAIL_EDIT_BUTTON = "Editar grupo"
    const val GROUP_DETAIL_ADD_USER_BUTTON = "Añadir participante"
    const val GROUP_DETAIL_DELETE_BUTTON = "Eliminar grupo"

    const val EXPENSE_DETAIL_EDIT_BUTTON = "Editar gasto"
    const val EXPENSE_DETAIL_DELETE_BUTTON = "Eliminar gasto"

    const val SETTLEMENT_DETAIL_EDIT_BUTTON = "Editar liquidación"
    const val SETTLEMENT_DETAIL_DELETE_BUTTON = "Eliminar liquidación"

    // TEXT BUTTONS
    const val FORGOT_PASSWORD_TEXT = "¿Has olvidado la contraseña?"
    const val NO_ACCOUNT_TEXT = "¿No tienes cuenta?"

    // FAB
    const val FAB_NEW_GROUP = "Nuevo grupo"
    const val FAB_NEW_EXPENSE = "Nuevo gasto"

    // INPUT LABELS
    const val EMAIL_INPUT_LABEL = "Email"
    const val PASSWORD_INPUT_LABEL = "Password"

    const val NEW_GROUP_NAME_LABEL = "Nombre"
    const val NEW_GROUP_DESCRIPTION_LABEL = "Descripción"

    const val NEW_EXPENSE_TITLE_LABEL = "Título gasto"
    const val NEW_EXPENSE_DESCRIPTION_LABEL = "Descripción gasto"
    const val NEW_EXPENSE_AMOUNT_LABEL = "Cantidad"

    const val NEW_SETTLEMENT_PAY_TO_LABEL = "Pagar a"
    const val NEW_SETTLEMENT_AMOUNT_LABEL = "Cantidad"

    // DETAIL LABELS
    const val GROUP_DETAIL_NAME_LABEL = "Nombre"
    const val GROUP_DETAIL_DESCRIPTION_LABEL = "Descripción"

    const val EXPENSE_DETAIL_NAME_LABEL = "Nombre"
    const val EXPENSE_DETAIL_DESCRIPTION_LABEL = "Descripción"
    const val EXPENSE_DETAIL_TOTAL_LABEL = "Total"
    const val EXPENSE_DETAIL_DATE_LABEL = "Fecha"
    const val EXPENSE_PAYER_LABEL = "Pagado por"

    const val SETTLEMENT_DETAIL_AMOUNT_LABEL = "Importe"
    const val SETTLEMENT_DETAIL_DATE_LABEL = "Fecha"

    // SCREENS
    const val GROUPS_SCREEN_TITLE = "Mis grupos"
    const val GROUPS_SCREEN_SUBTITLE = "Gestiona tus grupos de gastos"

    const val NEW_GROUP_SCREEN_TITLE = "Crea un grupo"
    const val NEW_GROUP_SCREEN_SUBTITLE =
        "Organiza gastos compartidos de forma sencilla."

    const val NEW_EXPENSE_SCREEN_TITLE = "Nuevo gasto"
    const val NEW_EXPENSE_SCREEN_SUBTITLE =
        "Añade un gasto y configura cómo se reparte entre los miembros."

    const val NEW_SETTLEMENT_SCREEN_TITLE = "Nueva liquidación"
    const val NEW_SETTLEMENT_SCREEN_SUBTITLE =
        "Registra un pago para ajustar el balance del grupo."

    // SECTIONS / TITLES
    const val GROUP_CARD = "Grupo"
    const val CARD_TITLE_SETTLEMENT = "Liquidación"

    const val GROUP_DETAIL_PARTICIPANTS_TITLE = "Participantes"

    const val EXPENSE_DETAIL_SPLIT_TITLE = "Reparto"
    const val EXPENSE_DETAIL_TOTAL_PREFIX = "Total:"

    const val SETTLEMENT_DETAIL_TITLE = "Liquidación"

    // BALANCE TEXTS
    const val USER_BALANCE_POSITIVE = "Se te debe"
    const val USER_BALANCE_NEGATIVE = "Debes"
    const val USER_BALANCE_EMPTY = "No hay deudas"

    // ICON DESCRIPTIONS
    const val EXPENSE_CARD_ICON_DESCRIPTION = "Icono gasto"
    const val ERROR_ICON_DESCRIPTION = "Error"

    // DIALOGS
    const val ERROR_TITLE_DIALOG = "Ha ocurrido un error"

    const val DELETE_GROUP_DIALOG_TITLE = "Eliminar grupo"
    const val DELETE_GROUP_DIALOG_MESSAGE =
        "¿Seguro que quieres eliminar este grupo?"

    const val DELETE_EXPENSE_DIALOG_TITLE = "Eliminar gasto"
    const val DELETE_EXPENSE_DIALOG_MESSAGE =
        "¿Seguro que quieres eliminar este gasto?"

    const val DELETE_SETTLEMENT_DIALOG_TITLE = "Eliminar liquidación"
    const val DELETE_SETTLEMENT_DIALOG_MESSAGE =
        "¿Seguro que quieres eliminar esta liquidación?"

    // PAYER SHEET
    const val SELECT_PAYER_TITLE = "Seleccionar pagador"
    const val SELECT_PAY_TYPE_TITLE = "Tipo de reparto"

    const val EQUAL_TYPE_PAY = "A partes iguales"
    const val MANUAL_TYPE_PAY = "Manual"

    const val PAYER_SUMMARY_TITLE = "Resumen del gasto"
    const val PAYER_SUMMARY_PAYER_LABEL = "Pagador"
    const val PAYER_SUMMARY_SPLIT_LABEL = "Reparto"
    const val PAYER_SUMMARY_NOT_SELECTED = "Sin seleccionar"
    const val PAYER_SUMMARY_MANUAL_AMOUNTS_LABEL = "Cantidades"

    // EMPTY STATE
    val EMPTY_STATE_ICON = Icons.Default.EmojiPeople

    const val EMPTY_GROUPS_TITLE = "Todavía no tienes grupos"
    const val EMPTY_GROUPS_MESSAGE =
        "Crea tu primer grupo para empezar a compartir gastos"

    const val EMPTY_MOVEMENTS_TITLE = "Todavía no hay movimientos"
    const val EMPTY_MOVEMENTS_MESSAGE = "Añade un gasto para empezar"

    // SEARCH
    const val SEARCH_PLACEHOLDER = "Buscar..."
    const val SEARCH_ICON_DESCRIPTION = "Buscar"
    
}