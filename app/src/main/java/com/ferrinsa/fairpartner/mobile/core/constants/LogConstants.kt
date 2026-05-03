package com.ferrinsa.fairpartner.mobile.core.constants

object LogConstants {

    // AUTH
    const val LOGIN_OK = "Login OK"
    const val LOGIN_ERROR = "Error login"

    // GENERIC / PARSING
    const val ERROR_PARSING_API_ERROR = "Error parsing API error response"

    // GROUP
    const val DEBUG_GROUPS_LOADED = "Groups loaded: %d"
    const val ERROR_LOADING_GROUPS = "Error loading groups"
    const val ERROR_LOADING_GROUP_DETAIL = "Error loading group detail"
    const val ERROR_DELETING_GROUP = "Error deleting group"
    const val ERROR_CREATING_GROUP = "Error creating expense group"

    // EXPENSE
    const val ERROR_LOADING_EXPENSES = "Error loading expenses and settlements"
    const val ERROR_LOADING_EXPENSE_DETAIL = "Error loading expense detail"
    const val ERROR_DELETING_EXPENSE = "Error deleting expense"
    const val ERROR_CREATING_EXPENSE = "Error creating expense"
    const val ERROR_LOADING_GROUP_FOR_EXPENSE = "Error loading group for expense"

    // SETTLEMENT
    const val ERROR_LOADING_SETTLEMENT_GROUP = "Error loading group for settlement"
    const val ERROR_CREATING_SETTLEMENT = "Error creating settlement"
    const val ERROR_LOADING_SETTLEMENT_DETAIL = "Error loading settlement detail"
    const val ERROR_DELETING_SETTLEMENT = "Error deleting settlement"

}