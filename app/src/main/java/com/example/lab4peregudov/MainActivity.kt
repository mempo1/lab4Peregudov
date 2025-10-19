package com.example.lab4peregudov

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)
        
        findViewById<Button>(R.id.btnTask1).setOnClickListener {
            startActivity(Intent(this, Task1Activity::class.java))
        }
        
        findViewById<Button>(R.id.btnTask2).setOnClickListener {
            startActivity(Intent(this, ViewPagerActivity::class.java))
        }
    }
}
