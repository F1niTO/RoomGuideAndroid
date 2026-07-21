package com.example.roomguideandroid.ui.contact

import com.example.roomguideandroid.ui.contact.SortType
import com.example.roomguideandroid.database.Contact

sealed interface ContactEvent {
    object SaveContact: ContactEvent
    object DismissContact: ContactEvent

    data class SetFirstName(val firstName: String): ContactEvent
    data class SetLastName(val lastname: String): ContactEvent
    data class SetPhoneNumber(val phoneNumber: String): ContactEvent

    object ShowDialog: ContactEvent
    object HideDialog: ContactEvent

    data class SortContacts(val sortType: SortType): ContactEvent
    data class DeleteContacts(val contact: Contact): ContactEvent
}