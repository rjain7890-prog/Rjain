package com.rjain.app

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "Hello from Rjain"
            textSize = 24f
            setPadding(64, 64, 64, 64)
        })
    }
}
