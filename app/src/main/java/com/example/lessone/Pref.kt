package com.example.lessone

import android.content.Context
class Pref (context: Context) {

    val pref = context.getSharedPreferences("key_on_board", Context.MODE_PRIVATE)

}