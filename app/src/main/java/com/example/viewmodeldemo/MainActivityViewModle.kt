package com.example.viewmodeldemo

import androidx.lifecycle.ViewModel

class MainActivityViewModle : ViewModel(){
    var count = 0

    fun updateCount(){
        ++count
    }
}