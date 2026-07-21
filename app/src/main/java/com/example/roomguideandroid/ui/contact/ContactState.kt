package com.example.roomguideandroid.ui.contact

import com.example.roomguideandroid.ui.contact.SortType
import com.example.roomguideandroid.database.Contact

data class ContactState(
    val contacts: List<Contact> = emptyList(),
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber : String = "",
    val isAddingContact: Boolean = false,
    val sortType: SortType = SortType.FIRST_NAME
)