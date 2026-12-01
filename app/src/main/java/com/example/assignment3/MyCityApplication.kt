package com.example.assignment3

import android.app.Application
import com.example.assignment3.data.DefaultAppContainer

class MyCityApplication : Application() {
    val container = DefaultAppContainer()
}