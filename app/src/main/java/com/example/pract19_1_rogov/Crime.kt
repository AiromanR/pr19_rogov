package com.example.pract19_1_rogov

import android.provider.ContactsContract.RawContacts.Data
import android.text.format.DateFormat
import android.widget.CheckBox
import java.util.Date
import java.util.UUID

data class Crime(val id: UUID = UUID.randomUUID(), var name:String,
                 val data: Date, var isSolved: Boolean = false) {
}