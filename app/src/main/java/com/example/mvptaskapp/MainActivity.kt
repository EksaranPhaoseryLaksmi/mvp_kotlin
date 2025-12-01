package com.example.mvptaskapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mvptaskapp.views.home.HomeFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Make sure to call super first
        super.onCreate(savedInstanceState)

        // Set the content view to a simple FrameLayout container
        val containerId = R.id.fragmentContainer
        setContentView(R.layout.activity_main)

        // Load HomeFragment if first launch
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(containerId, HomeFragment())
                .commit()
        }
    }
}
